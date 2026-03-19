# Zmienne konfiguracyjne
PKG := com.example.secretlab
MAIN_ACTIVITY := .MainActivity

.PHONY: help install build test logs ls-prefs cat-prefs clear-data

help: ## Wyświetla dostępne komendy
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | awk 'BEGIN {FS = ":.*?## "}; {printf "\033[36m%-15s\033[0m %s\n", $$1, $$2}'

start-emulator: ## Uruchamia emulator Medium_Phone
	emulator -avd Medium_Phone

install: ## Kompiluje, instaluje i uruchamia aplikację
	./gradlew installDebug
	adb shell am start -n $(PKG)/$(MAIN_ACTIVITY)

build: ## Buduje plik APK (bez instalacji)
	./gradlew assembleDebug

test: ## Uruchamia testy (niezbędne do zadań C04 i C07)
	./gradlew testDebugUnitTest

logs: ## Odpala Logcat
	adb logcat | grep "$(PKG)"

ls-prefs: ## Listuje pliki preferencji (rozwiązuje błąd Permission Denied)
	adb shell "run-as $(PKG) ls shared_prefs/"

cat-prefs: ## Wyświetla zawartość pliku (użycie: make cat-prefs FILE=nazwa.xml)
	@if [ -z "$(FILE)" ]; then echo "Użycie: make cat-prefs FILE=nazwa.xml"; \
	else adb shell "run-as $(PKG) cat shared_prefs/$(FILE)"; fi

clear-data: ## Resetuje aplikację (czyści SharedPrefs i bazę)
	adb shell pm clear $(PKG)
