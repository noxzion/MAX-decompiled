package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes.dex */
public final class p30 {
    public final AudioManager b;
    public int c;
    public int d;
    public AudioFocusRequest f;
    public final AudioManager.OnAudioFocusChangeListener g;
    public Object h;
    public Object i;
    public final /* synthetic */ int a = 0;
    public float e = 1.0f;

    public p30(Context context, Handler handler, g45 g45Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        audioManager.getClass();
        this.b = audioManager;
        this.h = g45Var;
        this.g = new o30(0, handler, this);
        this.c = 0;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                if (this.c != 0) {
                    int i = mze.a;
                    AudioManager audioManager = this.b;
                    if (i >= 26) {
                        AudioFocusRequest audioFocusRequest = this.f;
                        if (audioFocusRequest != null) {
                            audioManager.abandonAudioFocusRequest(audioFocusRequest);
                        }
                    } else {
                        audioManager.abandonAudioFocus((o30) this.g);
                    }
                    c(0);
                    break;
                }
                break;
            default:
                int i2 = this.c;
                if (i2 != 1 && i2 != 0) {
                    int i3 = oze.a;
                    AudioManager audioManager2 = this.b;
                    if (i3 < 26) {
                        audioManager2.abandonAudioFocus((o30) this.g);
                        break;
                    } else {
                        AudioFocusRequest audioFocusRequest2 = this.f;
                        if (audioFocusRequest2 != null) {
                            audioManager2.abandonAudioFocusRequest(audioFocusRequest2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(defpackage.k20 r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.i
            k20 r0 = (defpackage.k20) r0
            boolean r0 = defpackage.oze.a(r0, r6)
            if (r0 != 0) goto L3b
            r5.i = r6
            r0 = 0
            r1 = 1
            if (r6 != 0) goto L12
        L10:
            r2 = r0
            goto L2f
        L12:
            r2 = 3
            r3 = 2
            int r4 = r6.c
            switch(r4) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L25;
                case 3: goto L10;
                case 4: goto L25;
                case 5: goto L2f;
                case 6: goto L2f;
                case 7: goto L2f;
                case 8: goto L2f;
                case 9: goto L2f;
                case 10: goto L2f;
                case 11: goto L21;
                case 12: goto L2f;
                case 13: goto L2f;
                case 14: goto L27;
                case 15: goto L19;
                case 16: goto L1f;
                default: goto L19;
            }
        L19:
            java.lang.String r6 = "Unidentified audio usage: "
            defpackage.us8.l(r4, r6)
            goto L10
        L1f:
            r2 = 4
            goto L2f
        L21:
            int r6 = r6.a
            if (r6 != r1) goto L2f
        L25:
            r2 = r3
            goto L2f
        L27:
            r2 = r1
            goto L2f
        L29:
            java.lang.String r6 = "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."
            defpackage.ez3.j0(r6)
            goto L27
        L2f:
            r5.d = r2
            if (r2 == r1) goto L35
            if (r2 != 0) goto L36
        L35:
            r0 = r1
        L36:
            java.lang.String r5 = "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."
            defpackage.oyb.c(r5, r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.b(k20):void");
    }

    public final void c(int i) {
        switch (this.a) {
            case 0:
                if (this.c != i) {
                    this.c = i;
                    float f = i == 3 ? 0.2f : 1.0f;
                    if (this.e != f) {
                        this.e = f;
                        g45 g45Var = (g45) this.h;
                        if (g45Var != null) {
                            m45 m45Var = g45Var.a;
                            m45Var.k2(1, 2, Float.valueOf(m45Var.i1 * m45Var.M0.e));
                            break;
                        }
                    }
                }
                break;
            default:
                if (this.c != i) {
                    this.c = i;
                    float f2 = i == 4 ? 0.2f : 1.0f;
                    if (this.e != f2) {
                        this.e = f2;
                        h45 h45Var = (h45) this.h;
                        if (h45Var != null) {
                            n45 n45Var = h45Var.a;
                            n45Var.n2(1, 2, Float.valueOf(n45Var.l1 * n45Var.R0.e));
                            break;
                        }
                    }
                }
                break;
        }
    }

    public final int d(int i, boolean z) {
        int iRequestAudioFocus;
        int iRequestAudioFocus2;
        switch (this.a) {
            case 0:
                int i2 = 1;
                if (i == 1 || this.d != 1) {
                    a();
                    if (!z) {
                        i2 = -1;
                    }
                } else {
                    if (!z) {
                        return -1;
                    }
                    if (this.c != 1) {
                        int i3 = mze.a;
                        AudioManager audioManager = this.b;
                        o30 o30Var = (o30) this.g;
                        if (i3 >= 26) {
                            AudioFocusRequest audioFocusRequest = this.f;
                            if (audioFocusRequest == null) {
                                AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.d) : new AudioFocusRequest.Builder(this.f);
                                j20 j20Var = (j20) this.i;
                                boolean z2 = j20Var != null && j20Var.a == 1;
                                j20Var.getClass();
                                this.f = builder.setAudioAttributes(j20Var.a()).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(o30Var).build();
                            }
                            iRequestAudioFocus = audioManager.requestAudioFocus(this.f);
                        } else {
                            j20 j20Var2 = (j20) this.i;
                            j20Var2.getClass();
                            iRequestAudioFocus = audioManager.requestAudioFocus(o30Var, mze.x(j20Var2.c), this.d);
                        }
                        if (iRequestAudioFocus == 1) {
                            c(1);
                        } else {
                            c(0);
                            i2 = -1;
                        }
                    }
                }
                return i2;
            default:
                int i4 = 0;
                z = false;
                boolean z3 = false;
                if (i == 1 || this.d != 1) {
                    a();
                    c(0);
                    return 1;
                }
                if (!z) {
                    int i5 = this.c;
                    if (i5 != 1) {
                        return i5 != 3 ? 1 : 0;
                    }
                } else {
                    if (this.c == 2) {
                        return 1;
                    }
                    int i6 = oze.a;
                    AudioManager audioManager2 = this.b;
                    o30 o30Var2 = (o30) this.g;
                    if (i6 >= 26) {
                        AudioFocusRequest audioFocusRequest2 = this.f;
                        if (audioFocusRequest2 == null) {
                            AudioFocusRequest.Builder builder2 = audioFocusRequest2 == null ? new AudioFocusRequest.Builder(this.d) : new AudioFocusRequest.Builder(this.f);
                            k20 k20Var = (k20) this.i;
                            if (k20Var != null && k20Var.a == 1) {
                                z3 = true;
                            }
                            k20Var.getClass();
                            this.f = builder2.setAudioAttributes((AudioAttributes) k20Var.b().b).setWillPauseWhenDucked(z3).setOnAudioFocusChangeListener(o30Var2).build();
                        }
                        iRequestAudioFocus2 = audioManager2.requestAudioFocus(this.f);
                    } else {
                        k20 k20Var2 = (k20) this.i;
                        k20Var2.getClass();
                        int i7 = k20Var2.c;
                        if (i7 != 13) {
                            switch (i7) {
                                case 2:
                                    break;
                                case 3:
                                    i4 = 8;
                                    break;
                                case 4:
                                    i4 = 4;
                                    break;
                                case 5:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                    i4 = 5;
                                    break;
                                case 6:
                                    i4 = 2;
                                    break;
                                default:
                                    i4 = 3;
                                    break;
                            }
                        } else {
                            i4 = 1;
                        }
                        iRequestAudioFocus2 = audioManager2.requestAudioFocus(o30Var2, i4, this.d);
                    }
                    if (iRequestAudioFocus2 == 1) {
                        c(2);
                        return 1;
                    }
                    c(1);
                }
                return -1;
        }
    }

    public p30(Context context, Handler handler, h45 h45Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        audioManager.getClass();
        this.b = audioManager;
        this.h = h45Var;
        this.g = new o30(1, handler, this);
        this.c = 0;
    }
}
