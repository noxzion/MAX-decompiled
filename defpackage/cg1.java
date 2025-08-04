package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import java.io.IOException;
import org.webrtc.MediaStreamTrack;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class cg1 {
    public static final long[] h = {500, 535, 458, 535, 825};
    public final Context a;
    public final bg1 b;
    public final xzc c;
    public final r7e d;
    public final r7e e;
    public final r7e f;
    public MediaPlayer g;

    public cg1(Context context, bg1 bg1Var, xzc xzcVar) {
        this.a = context;
        this.b = bg1Var;
        this.c = xzcVar;
        final int i = 0;
        this.d = new r7e(new s16(this) { // from class: ag1
            public final /* synthetic */ cg1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return (AudioManager) this.b.a.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    case 1:
                        return (Vibrator) this.b.a.getSystemService("vibrator");
                    default:
                        vqc vqcVar = (vqc) this.b.c;
                        vqcVar.getClass();
                        return Boolean.valueOf(vqcVar.m(PmsKey.f97reconnectcallringtone, false));
                }
            }
        });
        final int i2 = 1;
        this.e = new r7e(new s16(this) { // from class: ag1
            public final /* synthetic */ cg1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return (AudioManager) this.b.a.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    case 1:
                        return (Vibrator) this.b.a.getSystemService("vibrator");
                    default:
                        vqc vqcVar = (vqc) this.b.c;
                        vqcVar.getClass();
                        return Boolean.valueOf(vqcVar.m(PmsKey.f97reconnectcallringtone, false));
                }
            }
        });
        final int i3 = 2;
        this.f = new r7e(new s16(this) { // from class: ag1
            public final /* synthetic */ cg1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return (AudioManager) this.b.a.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    case 1:
                        return (Vibrator) this.b.a.getSystemService("vibrator");
                    default:
                        vqc vqcVar = (vqc) this.b.c;
                        vqcVar.getClass();
                        return Boolean.valueOf(vqcVar.m(PmsKey.f97reconnectcallringtone, false));
                }
            }
        });
    }

    public final void a(za6 za6Var, final boolean z) {
        udd.q("RingtoneManagerTag", " start ringtone");
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Main (UI) thread expected".toString());
        }
        udd.q("RingtoneManagerTag", " stop ringtone");
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Main (UI) thread expected".toString());
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        this.g = null;
        try {
            c();
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            Context context = this.a;
            Integer num = (Integer) za6Var.a;
            if (num != null) {
                try {
                    mediaPlayer2.setDataSource(context.getResources().openRawResourceFd(num.intValue()));
                } catch (IOException e) {
                    udd.u("RingtoneManagerTag", e, e.getMessage(), new Object[0]);
                }
            }
            mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(0).build());
            mediaPlayer2.setLooping(z);
            mediaPlayer2.setOnPreparedListener(new yf1());
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: zf1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) throws IllegalStateException {
                    if (z) {
                        return;
                    }
                    this.c();
                }
            });
            mediaPlayer2.prepareAsync();
            this.g = mediaPlayer2;
        } catch (IOException e2) {
            udd.s("RingtoneManagerTag", "Got error during init player", e2);
        }
    }

    public final void b() {
        udd.q("RingtoneManagerTag", " startVibrate");
        r7e r7eVar = this.e;
        if (((Vibrator) r7eVar.getValue()).hasVibrator()) {
            ((Vibrator) r7eVar.getValue()).cancel();
            ((Vibrator) r7eVar.getValue()).vibrate(VibrationEffect.createWaveform(h, 0), new AudioAttributes.Builder().setContentType(4).setUsage(6).build());
        }
    }

    public final void c() throws IllegalStateException {
        udd.q("RingtoneManagerTag", " stop all");
        udd.q("RingtoneManagerTag", " stop ringtone");
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Main (UI) thread expected".toString());
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        this.g = null;
        udd.q("RingtoneManagerTag", " stopVibrate");
        ((Vibrator) this.e.getValue()).cancel();
    }
}
