# App Semana 6 – Login (Firebase) + GPS + Realtime Database

Aplicación Android de ejemplo que **autentica** con Firebase (correo/contraseña), obtiene la **ubicación GPS** del dispositivo y **almacena la posición** en **Firebase Realtime Database**.

## ✅ Requisitos
- Android Studio Iguana/Koala o superior
- Dispositivo físico con Google Play Services **o** un AVD con Google APIs
- Cuenta de Firebase y proyecto creado

## 🔧 Configuración rápida (10 pasos)
1. Crea un proyecto en [Firebase Console](https://console.firebase.google.com/).
2. Agrega una app **Android** con tu `applicationId` (ver `app/build.gradle`).
3. Descarga **google-services.json** y colócalo en `app/` (junto a `build.gradle` del módulo).
4. En **Authentication** → Métodos de acceso → habilita **Email/Password**.
5. En **Realtime Database** → Crea base y deja **modo de prueba** *solo* para desarrollo.
6. Abre este proyecto en Android Studio y **sincroniza Gradle**.
7. Revisa `app/build.gradle`: usa BOM de Firebase y dependencias incluidas.
8. Asegúrate de los permisos en `AndroidManifest.xml` (INTERNET, ACCESS_FINE_LOCATION).
9. Ejecuta en dispositivo/AVD. En **Login** ingresa un **usuario ya creado** en Firebase Auth.
10. En **Menu** presiona **“Guardar ubicación”**: verás el registro en Realtime DB.

## 🧭 Estructura
- `app/src/main/java/.../LoginActivity.java`: login con FirebaseAuth.
- `app/src/main/java/.../MenuActivity.java`: obtiene ubicación (FusedLocation) y guarda en DB.
- `app/src/main/java/.../model/Ubicacion.java`: POJO para lat/lon/timestamp/uid.
- `app/src/main/res/layout/activity_login.xml`: UI de login.
- `app/src/main/res/layout/activity_menu.xml`: UI para guardar ubicación.
- `AndroidManifest.xml`: permisos y activities.
- `USERS_STORIES.md`: historias de usuario para la rúbrica.

## 🗄️ Reglas de ejemplo (Realtime Database)
> Para desarrollo (no producción):
```
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
```
> Producción: restringe a `auth != null` y nodos por usuario.

## 🧪 Pruebas sugeridas
- Usuario válido / inválido
- Permiso de ubicación concedido / denegado
- Sin señal GPS (usa `getLastLocation` con `FusedLocationProviderClient`)
- Verifica que se crea `/ubicaciones/{uid}/{pushId}` con lat/lon/timestamp

## ⚠️ Notas
- Debes **agregar tu `google-services.json`** (no se incluye por seguridad).
- Si compilas con **API 33+**, agrega `POST_NOTIFICATIONS` si usas notificaciones (no usado aquí).
- Compatibilidad probada desde **API 21 (Lollipop)**.

---
© 2025 – Plantilla educativa para AIEP
