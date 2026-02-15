package com.example.accounting.data.di

import android.content.Context
import androidx.room.Room
import com.example.accounting.data.local.AccountingDatabase
import com.example.accounting.data.local.dao.*
import com.example.accounting.data.repository.*
import com.example.accounting.domain.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AccountingDatabase {
        return Room.databaseBuilder(
            context,
            AccountingDatabase::class.java,
            "accounting_db"
        ).build()
    }

    @Provides
    fun provideTransactionDao(db: AccountingDatabase): TransactionDao = db.transactionDao()

    @Provides
    fun provideAccountDao(db: AccountingDatabase): AccountDao = db.accountDao()

    @Provides
    fun provideCategoryDao(db: AccountingDatabase): CategoryDao = db.categoryDao()

    @Provides
    fun provideContactDao(db: AccountingDatabase): ContactDao = db.contactDao()

    @Provides
    fun provideBudgetDao(db: AccountingDatabase): BudgetDao = db.budgetDao()

    @Provides
    @Singleton
    fun provideTransactionRepository(dao: TransactionDao): TransactionRepository =
        TransactionRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideAccountRepository(dao: AccountDao): AccountRepository =
        AccountRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideContactRepository(dao: ContactDao): ContactRepository =
        ContactRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideCategoryRepository(dao: CategoryDao): CategoryRepository =
        CategoryRepositoryImpl(dao)
}
