package com.foxlauncher.home;

import android.accessibilityservice.AccessibilityService;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

/**
 * Makes the remote's volume keys always change the media volume, in every app.
 *
 * Some apps, YouTube for Android TV among them, take the volume keys and do nothing with them,
 * so the volume never changes while they are on screen. An accessibility service sees the keys
 * before any app, so this one handles them itself and the app never gets them.
 *
 * Turned on once over adb:
 * adb shell settings put secure enabled_accessibility_services com.foxlauncher.home/com.foxlauncher.home.VolumeKeys
 * adb shell settings put secure accessibility_enabled 1
 */
public final class VolumeKeys extends AccessibilityService {

    @Override
    protected boolean onKeyEvent(KeyEvent event) {
        int direction;
        switch (event.getKeyCode()) {
            case KeyEvent.KEYCODE_VOLUME_UP:
                direction = AudioManager.ADJUST_RAISE;
                break;
            case KeyEvent.KEYCODE_VOLUME_DOWN:
                direction = AudioManager.ADJUST_LOWER;
                break;
            case KeyEvent.KEYCODE_VOLUME_MUTE:
                direction = AudioManager.ADJUST_TOGGLE_MUTE;
                break;
            default:
                return false;
        }
        // Held keys repeat their key-down, so holding the key keeps moving the volume.
        if (event.getAction() == KeyEvent.ACTION_DOWN
                && (direction != AudioManager.ADJUST_TOGGLE_MUTE || event.getRepeatCount() == 0)) {
            ((AudioManager) getSystemService(AUDIO_SERVICE))
                    .adjustStreamVolume(AudioManager.STREAM_MUSIC, direction, AudioManager.FLAG_SHOW_UI);
        }
        return true;
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override
    public void onInterrupt() {
    }
}
