package com.kirabium.relayance.cucumber

import io.cucumber.android.runner.CucumberAndroidJUnitRunner
import io.cucumber.junit.CucumberOptions

// @CucumberOptions indique à Cucumber où trouver les fichiers .feature
// et où se trouvent les classes qui implémentent les étapes (glue)
@CucumberOptions(
    features = ["features"],         // dossier dans assets/
    glue = ["com.kirabium.relayance.cucumber.steps"] // package des Steps
)
class CucumberRunner : CucumberAndroidJUnitRunner()