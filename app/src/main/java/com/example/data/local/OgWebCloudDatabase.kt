package com.example.data.local

import android.content.Context
import androidx.room.*
import com.example.data.model.AdmissionApplication
import com.example.data.model.AnalyticsEvent
import com.example.data.model.Course
import com.example.data.model.User
import kotlinx.coroutines.flow.Flow

class Converters {
    @TypeConverter
    fun fromStringList(value: List<String>?): String {
        return value?.joinToString(";;") ?: ""
    }

    @TypeConverter
    fun toStringList(value: String?): List<String> {
        if (value.isNullOrBlank()) return emptyList()
        return value.split(";;").filter { it.isNotBlank() }
    }
}

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: String): User?

    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<User>)
}

@Dao
interface CourseDao {
    @Query("SELECT * FROM courses")
    fun getAllCourses(): Flow<List<Course>>

    @Query("SELECT * FROM courses WHERE isFlagship = 1 LIMIT 1")
    suspend fun getFlagshipCourse(): Course?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourses(courses: List<Course>)
}

@Dao
interface AnalyticsDao {
    @Query("SELECT * FROM analytics_events ORDER BY timestamp DESC LIMIT 50")
    fun getRecentEvents(): Flow<List<AnalyticsEvent>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: AnalyticsEvent)

    @Query("SELECT COUNT(*) FROM analytics_events")
    suspend fun getEventCount(): Int
}

@Dao
interface AdmissionDao {
    @Query("SELECT * FROM admissions ORDER BY submittedAt DESC")
    fun getAllApplications(): Flow<List<AdmissionApplication>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApplication(application: AdmissionApplication)
}

@Database(
    entities = [User::class, Course::class, AnalyticsEvent::class, AdmissionApplication::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class OgWebCloudDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun courseDao(): CourseDao
    abstract fun analyticsDao(): AnalyticsDao
    abstract fun admissionDao(): AdmissionDao

    companion object {
        @Volatile
        private var INSTANCE: OgWebCloudDatabase? = null

        fun getDatabase(context: Context): OgWebCloudDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    OgWebCloudDatabase::class.java,
                    "og_web_cloud_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
