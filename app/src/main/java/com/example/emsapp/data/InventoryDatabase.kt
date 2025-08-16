package com.example.emsapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.emsapp.Item

@Database(
    //specifies the list of entity classes that are part of this database
    entities = [Item::class],
    //It defines the version of your database.
    // You will increment this number when you make schema changes
    // (e.g., add or modify tables or columns) and provide a migration strategy.
    version = 1,
    //It indicates whether Room should export the database's schema into a JSON file.
    // If you do not need to maintain a version history of the schema.
    exportSchema = false
)
abstract class InventoryDatabase: RoomDatabase() {
    abstract fun itemDao(): ItemDao
     companion object {
        @Volatile // It ensures once a thread sets INSTANCE, other threads immediately see the updated reference.
        private var INSTANCE: InventoryDatabase? = null

        fun getDatabase(context: Context): InventoryDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,//use the application's context to prevent a common memory leak issue
                    InventoryDatabase::class.java,//tell Room which database class to build
                    "item_database"//name of the database file that will be created on the device
                )
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

