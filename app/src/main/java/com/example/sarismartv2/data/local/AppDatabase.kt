package com.example.sarismartv2.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.sarismartv2.data.local.dao.ProductDao
import com.example.sarismartv2.data.local.dao.SaleDao
import com.example.sarismartv2.data.local.dao.UtangDao
import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.local.entity.Sale
import com.example.sarismartv2.data.local.entity.Utang

@Database(
    entities = [Product::class, Sale::class, Utang::class],
    version = 3
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
    abstract fun saleDao(): SaleDao
    abstract fun utangDao(): UtangDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sarismart_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}