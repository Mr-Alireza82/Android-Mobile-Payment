/*
package com.fanavacard.mobile.core.database

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

*/
/*Repository

Example:

class MerchantRepositoryImpl @Inject constructor(
    private val merchantDao: MerchantDao
) : MerchantRepository*//*


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindMerchantRepository(
        impl: MerchantRepositoryImpl
    ): MerchantRepository
}
*/
