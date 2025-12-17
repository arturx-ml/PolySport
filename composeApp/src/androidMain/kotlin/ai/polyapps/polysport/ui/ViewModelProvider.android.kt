package ai.polyapps.polysport.ui

import ai.polyapps.polysport.PolySportApplication
import ai.polyapps.polysport.presentation.MarketsViewModel

actual fun getMarketsViewModel(): MarketsViewModel {
    return PolySportApplication.getAppModule().createMarketsViewModel()
}
