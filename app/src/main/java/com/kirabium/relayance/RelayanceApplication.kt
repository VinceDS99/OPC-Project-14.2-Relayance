package com.kirabium.relayance

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// @HiltAndroidApp déclenche la génération de code Hilt
// et initialise le conteneur d'injection de dépendances
// pour toute l'application
@HiltAndroidApp
class RelayanceApplication : Application()