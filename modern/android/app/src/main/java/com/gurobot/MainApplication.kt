package com.gurobot

import android.app.Application
import android.os.Build
import com.facebook.react.PackageList
import com.facebook.react.ReactApplication
import com.facebook.react.ReactHost
import com.facebook.react.ReactNativeApplicationEntryPoint.loadReactNative
import com.facebook.react.defaults.DefaultReactHost.getDefaultReactHost

class MainApplication : Application(), ReactApplication {

  override val reactHost: ReactHost by lazy {
    getDefaultReactHost(
      context = applicationContext,
      packageList =
        PackageList(this).packages.apply {
          // Packages that cannot be autolinked yet can be added manually here, for example:
          // add(MyReactNativePackage())
          add(GuRobotUdpPackage())
          add(GuRobotWifiPackage())
          add(GuRobotPreferencesPackage())
          add(GuRobotDiagnosticsPackage())
        },
    )
  }

  override fun onCreate() {
    super.onCreate()
    GuRobotDiagnosticStore.append(this, "Application start; Android ${'
  }
}
}{Build.VERSION.RELEASE}; SDK ${'
  }
}
}{Build.VERSION.SDK_INT}; ABI ${'
  }
}
}{Build.SUPPORTED_ABIS.joinToString()}")
    try {
      assets.open("index.android.bundle").use { }
      GuRobotDiagnosticStore.append(this, "JS bundle asset found: index.android.bundle")
    } catch (error: Exception) {
      GuRobotDiagnosticStore.append(this, "ERROR: JS bundle asset missing: ${'
  }
}
}{error.javaClass.simpleName}: ${'
  }
}
}{error.message}")
      try { GuRobotDiagnosticStore.export(this) } catch (exportError: Exception) {
        GuRobotDiagnosticStore.append(this, "ERROR: automatic diagnostic export failed: ${'
  }
}
}{exportError.message}")
      }
    }
    loadReactNative(this)
  }
}
