package com.pmdm.comunify.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    // Un metodo provideXxx() con @Provides y @Singleton por cada DaoMock y Repository, p. ej.:
    // @Provides
    // @Singleton
    // fun provideUsuarioDaoMock(): UsuarioDaoMock = UsuarioDaoMock()
}
