package defpackage;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import androidx.media3.common.PlaybackException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public abstract class qa7 {
    public static final gt6 a;

    static {
        String[] strArr = {MediaMetadataCompat.METADATA_KEY_COMPOSER, MediaMetadataCompat.METADATA_KEY_COMPILATION, MediaMetadataCompat.METADATA_KEY_DATE, MediaMetadataCompat.METADATA_KEY_YEAR, MediaMetadataCompat.METADATA_KEY_GENRE, MediaMetadataCompat.METADATA_KEY_TRACK_NUMBER, MediaMetadataCompat.METADATA_KEY_NUM_TRACKS, MediaMetadataCompat.METADATA_KEY_DISC_NUMBER, MediaMetadataCompat.METADATA_KEY_ALBUM_ARTIST, MediaMetadataCompat.METADATA_KEY_ART, MediaMetadataCompat.METADATA_KEY_ART_URI, MediaMetadataCompat.METADATA_KEY_ALBUM_ART, MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, MediaMetadataCompat.METADATA_KEY_USER_RATING, MediaMetadataCompat.METADATA_KEY_RATING, MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE, MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE, MediaMetadataCompat.METADATA_KEY_DISPLAY_DESCRIPTION, MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON, MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI, MediaMetadataCompat.METADATA_KEY_MEDIA_ID, MediaMetadataCompat.METADATA_KEY_MEDIA_URI, MediaMetadataCompat.METADATA_KEY_BT_FOLDER_TYPE, MediaMetadataCompat.METADATA_KEY_ADVERTISEMENT, MediaMetadataCompat.METADATA_KEY_DOWNLOAD_STATUS, "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"};
        int i = gt6.c;
        Object[] objArr = new Object[32];
        objArr[0] = MediaMetadataCompat.METADATA_KEY_TITLE;
        objArr[1] = MediaMetadataCompat.METADATA_KEY_ARTIST;
        objArr[2] = MediaMetadataCompat.METADATA_KEY_DURATION;
        objArr[3] = MediaMetadataCompat.METADATA_KEY_ALBUM;
        objArr[4] = MediaMetadataCompat.METADATA_KEY_AUTHOR;
        objArr[5] = MediaMetadataCompat.METADATA_KEY_WRITER;
        System.arraycopy(strArr, 0, objArr, 6, 26);
        a = gt6.i(32, objArr);
    }

    public static long a(cya cyaVar, a88 a88Var, long j) {
        long j2 = cyaVar == null ? 0L : cyaVar.c;
        long jC = c(cyaVar, a88Var, j);
        long jD = d(a88Var);
        return jD == -9223372036854775807L ? Math.max(jC, j2) : oze.k(j2, jC, jD);
    }

    public static byte[] b(Bitmap bitmap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long c(cya cyaVar, a88 a88Var, long j) {
        if (cyaVar == null) {
            return 0L;
        }
        long jMax = cyaVar.b;
        if (cyaVar.a == 3) {
            jMax = Math.max(0L, jMax + ((long) (cyaVar.o * ((j == -9223372036854775807L ? null : Long.valueOf(j)) != null ? r3.longValue() : SystemClock.elapsedRealtime() - cyaVar.w0))));
        }
        long j2 = jMax;
        long jD = d(a88Var);
        return jD == -9223372036854775807L ? Math.max(0L, j2) : oze.k(j2, 0L, jD);
    }

    public static long d(a88 a88Var) {
        if (a88Var == null || !a88Var.a.containsKey(MediaMetadataCompat.METADATA_KEY_DURATION)) {
            return -9223372036854775807L;
        }
        long jA = a88Var.a(MediaMetadataCompat.METADATA_KEY_DURATION);
        if (jA <= 0) {
            return -9223372036854775807L;
        }
        return jA;
    }

    public static long e(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                throw new IllegalArgumentException(wn6.h(i, "Unrecognized FolderType: "));
        }
    }

    public static int f(long j) {
        if (j == 0) {
            return 0;
        }
        if (j == 1) {
            return 1;
        }
        if (j == 2) {
            return 2;
        }
        if (j == 3) {
            return 3;
        }
        if (j == 4) {
            return 4;
        }
        if (j == 5) {
            return 5;
        }
        return j == 6 ? 6 : 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.c58 g(defpackage.l68 r17, android.graphics.Bitmap r18) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa7.g(l68, android.graphics.Bitmap):c58");
    }

    public static l68 h(c58 c58Var) {
        c58Var.getClass();
        r58 r58Var = new r58();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        Collections.emptyList();
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        String str = c58Var.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        it4 it4Var = new it4();
        it4Var.a = c58Var.w0;
        d68 d68Var2 = new d68(it4Var);
        z78 z78VarJ = j(c58Var, 0);
        v58 v58Var = new v58(r58Var);
        z58 z58Var = new z58(x58Var);
        if (z78VarJ == null) {
            z78VarJ = z78.J;
        }
        return new l68(str2, v58Var, null, z58Var, z78VarJ, d68Var2);
    }

    public static l68 i(String str, a88 a88Var, int i) {
        d68 d68Var;
        r58 r58Var = new r58();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        Collections.emptyList();
        e8c e8cVar2 = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var2 = d68.d;
        if (str == null) {
            str = null;
        }
        CharSequence charSequence = a88Var.a.getCharSequence(MediaMetadataCompat.METADATA_KEY_MEDIA_URI);
        String string = charSequence != null ? charSequence.toString() : null;
        if (string != null) {
            it4 it4Var = new it4();
            it4Var.a = Uri.parse(string);
            d68Var = new d68(it4Var);
        } else {
            d68Var = d68Var2;
        }
        z78 z78VarK = k(a88Var, i);
        if (str == null) {
            str = "";
        }
        return new l68(str, new v58(r58Var), null, new z58(x58Var), z78VarK != null ? z78VarK : z78.J, d68Var);
    }

    public static z78 j(c58 c58Var, int i) {
        dyb dybVar;
        byte[] bArrB;
        if (c58Var == null) {
            return z78.J;
        }
        x78 x78Var = new x78();
        x78Var.f = c58Var.c;
        x78Var.g = c58Var.o;
        x78Var.m = c58Var.Y;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                dybVar = new dyb(i, -1.0f);
                break;
            default:
                dybVar = null;
                break;
        }
        x78Var.i = q(dybVar);
        Bitmap bitmap = c58Var.X;
        if (bitmap != null) {
            try {
                bArrB = b(bitmap);
            } catch (IOException e) {
                ez3.k0("Failed to convert iconBitmap to artworkData", e);
                bArrB = null;
            }
            x78Var.f(bArrB, 3);
        }
        Bundle bundle = c58Var.Z;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey(MediaDescriptionCompat.EXTRA_BT_FOLDER_TYPE)) {
            x78Var.p = Integer.valueOf(f(bundle2.getLong(MediaDescriptionCompat.EXTRA_BT_FOLDER_TYPE)));
            bundle2.remove(MediaDescriptionCompat.EXTRA_BT_FOLDER_TYPE);
        }
        x78Var.q = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            x78Var.G = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        CharSequence charSequence = c58Var.b;
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            x78Var.a = charSequence;
        } else {
            x78Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            x78Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            x78Var.H = bundle2;
        }
        x78Var.r = Boolean.TRUE;
        return new z78(x78Var);
    }

    public static z78 k(a88 a88Var, int i) {
        dyb dybVarA;
        dyb dybVarA2;
        dyb dybVar;
        String string;
        if (a88Var == null) {
            return z78.J;
        }
        x78 x78Var = new x78();
        Bundle bundle = a88Var.a;
        CharSequence charSequence = bundle.getCharSequence(MediaMetadataCompat.METADATA_KEY_TITLE);
        CharSequence charSequence2 = bundle.getCharSequence(MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE);
        x78Var.a = charSequence != null ? charSequence : charSequence2;
        Bitmap bitmap = null;
        if (charSequence == null) {
            charSequence2 = null;
        }
        x78Var.e = charSequence2;
        x78Var.f = bundle.getCharSequence(MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE);
        x78Var.g = bundle.getCharSequence(MediaMetadataCompat.METADATA_KEY_DISPLAY_DESCRIPTION);
        x78Var.b = bundle.getCharSequence(MediaMetadataCompat.METADATA_KEY_ARTIST);
        x78Var.c = bundle.getCharSequence(MediaMetadataCompat.METADATA_KEY_ALBUM);
        x78Var.d = bundle.getCharSequence(MediaMetadataCompat.METADATA_KEY_ALBUM_ARTIST);
        try {
            dybVarA = dyb.a(bundle.getParcelable(MediaMetadataCompat.METADATA_KEY_RATING));
        } catch (Exception unused) {
            dybVarA = null;
        }
        x78Var.j = q(dybVarA);
        if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_DURATION)) {
            long jA = a88Var.a(MediaMetadataCompat.METADATA_KEY_DURATION);
            if (jA >= 0) {
                x78Var.i(Long.valueOf(jA));
            }
        }
        try {
            dybVarA2 = dyb.a(bundle.getParcelable(MediaMetadataCompat.METADATA_KEY_USER_RATING));
        } catch (Exception unused2) {
            dybVarA2 = null;
        }
        ayb aybVarQ = q(dybVarA2);
        if (aybVarQ != null) {
            x78Var.i = aybVarQ;
        } else {
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    dybVar = new dyb(i, -1.0f);
                    break;
                default:
                    dybVar = null;
                    break;
            }
            x78Var.i = q(dybVar);
        }
        if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_YEAR)) {
            x78Var.s = Integer.valueOf((int) a88Var.a(MediaMetadataCompat.METADATA_KEY_YEAR));
        }
        String[] strArr = {MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI, MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI};
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 < 2) {
                String str = strArr[i3];
                if (bundle.containsKey(str)) {
                    CharSequence charSequence3 = bundle.getCharSequence(str);
                    if (charSequence3 != null) {
                        string = charSequence3.toString();
                    }
                } else {
                    i3++;
                }
            }
        }
        string = null;
        if (string != null) {
            x78Var.m = Uri.parse(string);
        }
        String[] strArr2 = {MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON, MediaMetadataCompat.METADATA_KEY_ALBUM_ART};
        while (true) {
            if (i2 < 2) {
                String str2 = strArr2[i2];
                if (bundle.containsKey(str2)) {
                    try {
                        bitmap = (Bitmap) bundle.getParcelable(str2);
                    } catch (Exception unused3) {
                    }
                } else {
                    i2++;
                }
            }
        }
        if (bitmap != null) {
            try {
                x78Var.f(b(bitmap), 3);
            } catch (IOException e) {
                ez3.k0("Failed to convert artworkBitmap to artworkData", e);
            }
        }
        boolean zContainsKey = bundle.containsKey(MediaMetadataCompat.METADATA_KEY_BT_FOLDER_TYPE);
        x78Var.q = Boolean.valueOf(zContainsKey);
        if (zContainsKey) {
            x78Var.p = Integer.valueOf(f(a88Var.a(MediaMetadataCompat.METADATA_KEY_BT_FOLDER_TYPE)));
        }
        if (bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            x78Var.G = Integer.valueOf((int) a88Var.a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
        }
        x78Var.r = Boolean.TRUE;
        Bundle bundle2 = new Bundle(bundle);
        rue it = a.iterator();
        while (it.hasNext()) {
            bundle2.remove((String) it.next());
        }
        if (!bundle2.isEmpty()) {
            x78Var.H = bundle2;
        }
        return new z78(x78Var);
    }

    public static a88 l(z78 z78Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        c9 c9Var = new c9(15);
        c9Var.o(MediaMetadataCompat.METADATA_KEY_MEDIA_ID, str);
        CharSequence charSequence = z78Var.a;
        if (charSequence != null) {
            c9Var.p(MediaMetadataCompat.METADATA_KEY_TITLE, charSequence);
        }
        CharSequence charSequence2 = z78Var.e;
        if (charSequence2 != null) {
            c9Var.p(MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE, charSequence2);
        }
        CharSequence charSequence3 = z78Var.f;
        if (charSequence3 != null) {
            c9Var.p(MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE, charSequence3);
        }
        CharSequence charSequence4 = z78Var.g;
        if (charSequence4 != null) {
            c9Var.p(MediaMetadataCompat.METADATA_KEY_DISPLAY_DESCRIPTION, charSequence4);
        }
        CharSequence charSequence5 = z78Var.b;
        if (charSequence5 != null) {
            c9Var.p(MediaMetadataCompat.METADATA_KEY_ARTIST, charSequence5);
        }
        CharSequence charSequence6 = z78Var.c;
        if (charSequence6 != null) {
            c9Var.p(MediaMetadataCompat.METADATA_KEY_ALBUM, charSequence6);
        }
        CharSequence charSequence7 = z78Var.d;
        if (charSequence7 != null) {
            c9Var.p(MediaMetadataCompat.METADATA_KEY_ALBUM_ARTIST, charSequence7);
        }
        if (z78Var.t != null) {
            c9Var.k(r4.intValue(), MediaMetadataCompat.METADATA_KEY_YEAR);
        }
        if (uri != null) {
            c9Var.o(MediaMetadataCompat.METADATA_KEY_MEDIA_URI, uri.toString());
        }
        Uri uri2 = z78Var.m;
        if (uri2 != null) {
            c9Var.o(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI, uri2.toString());
            c9Var.o(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, uri2.toString());
        }
        if (bitmap != null) {
            c9Var.j(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON, bitmap);
            c9Var.j(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, bitmap);
        }
        Integer num = z78Var.p;
        if (num != null && num.intValue() != -1) {
            c9Var.k(e(num.intValue()), MediaMetadataCompat.METADATA_KEY_BT_FOLDER_TYPE);
        }
        if (j == -9223372036854775807L && (l = z78Var.h) != null) {
            j = l.longValue();
        }
        if (j != -9223372036854775807L) {
            c9Var.k(j, MediaMetadataCompat.METADATA_KEY_DURATION);
        }
        dyb dybVarR = r(z78Var.i);
        if (dybVarR != null) {
            c9Var.l(MediaMetadataCompat.METADATA_KEY_USER_RATING, dybVarR);
        }
        dyb dybVarR2 = r(z78Var.j);
        if (dybVarR2 != null) {
            c9Var.l(MediaMetadataCompat.METADATA_KEY_RATING, dybVarR2);
        }
        if (z78Var.H != null) {
            c9Var.k(r4.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        Bundle bundle = z78Var.I;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    c9Var.p(str2, (CharSequence) obj);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    c9Var.k(((Number) obj).longValue(), str2);
                }
            }
        }
        return new a88((Bundle) c9Var.b);
    }

    public static PlaybackException m(cya cyaVar) {
        if (cyaVar == null || cyaVar.a != 7) {
            return null;
        }
        CharSequence charSequence = cyaVar.Z;
        String string = charSequence != null ? charSequence.toString() : null;
        int iT = t(cyaVar.Y);
        if (iT == -5) {
            iT = 2000;
        } else if (iT == -1) {
            iT = 1000;
        }
        int i = iT;
        Bundle bundle = cyaVar.z0;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new PlaybackException(string, null, i, bundle, SystemClock.elapsedRealtime());
    }

    public static int n(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                ez3.j0("Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i2;
    }

    public static int o(qza qzaVar) {
        if (qzaVar.X() != null) {
            return 7;
        }
        int playbackState = qzaVar.getPlaybackState();
        boolean zC0 = oze.c0(qzaVar, true);
        if (playbackState == 1) {
            return 0;
        }
        if (playbackState == 2) {
            return zC0 ? 2 : 6;
        }
        if (playbackState == 3) {
            return zC0 ? 2 : 3;
        }
        if (playbackState == 4) {
            return 1;
        }
        throw new IllegalArgumentException(wn6.h(playbackState, "Unrecognized State: "));
    }

    public static long p(int i) {
        if (i == -1) {
            return -1L;
        }
        return i;
    }

    public static ayb q(dyb dybVar) {
        if (dybVar == null) {
            return null;
        }
        boolean z = false;
        float f = dybVar.b;
        int i = dybVar.a;
        switch (i) {
            case 1:
                if (!dybVar.c()) {
                    break;
                } else {
                    if (i == 1) {
                        z = f == 1.0f;
                    }
                    break;
                }
            case 2:
                if (!dybVar.c()) {
                    break;
                } else {
                    if (i == 2) {
                        z = f == 1.0f;
                    }
                    break;
                }
            case 3:
                if (!dybVar.c()) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (!dybVar.c()) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (!dybVar.c()) {
                    break;
                } else {
                    break;
                }
            case 6:
                if (!dybVar.c()) {
                    break;
                } else {
                    if (i != 6 || !dybVar.c()) {
                        f = -1.0f;
                    }
                    break;
                }
                break;
        }
        return null;
    }

    public static dyb r(ayb aybVar) {
        if (aybVar == null) {
            return null;
        }
        int iX = x(aybVar);
        if (!aybVar.b()) {
            switch (iX) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    return new dyb(iX, -1.0f);
                default:
                    return null;
            }
        }
        switch (iX) {
            case 1:
                return new dyb(1, ((lf6) aybVar).c ? 1.0f : 0.0f);
            case 2:
                return new dyb(2, ((uie) aybVar).c ? 1.0f : 0.0f);
            case 3:
            case 4:
            case 5:
                return dyb.d(iX, ((vod) aybVar).c);
            case 6:
                float f = ((kma) aybVar).b;
                if (f < 0.0f || f > 100.0f) {
                    return null;
                }
                return new dyb(6, f);
            default:
                return null;
        }
    }

    public static int s(int i) {
        if (i == -1 || i == 0) {
            return 0;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                ez3.j0("Unrecognized PlaybackStateCompat.RepeatMode: " + i + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i2;
    }

    public static int t(int i) {
        switch (i) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return -102;
            case 4:
                return -103;
            case 5:
                return -104;
            case 6:
                return -105;
            case 7:
                return -106;
            case 8:
                return -110;
            case 9:
                return -107;
            case 10:
                return 1;
            case 11:
                return -109;
            default:
                return -1;
        }
    }

    public static boolean u(int i) {
        if (i == -1 || i == 0) {
            return false;
        }
        if (i == 1 || i == 2) {
            return true;
        }
        throw new IllegalArgumentException(wn6.h(i, "Unrecognized ShuffleMode: "));
    }

    public static void v(ch7 ch7Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        long j = 3000;
        while (true) {
            try {
                try {
                    ch7Var.get(j, TimeUnit.MILLISECONDS);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } catch (InterruptedException unused) {
                    z = true;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 >= CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS) {
                        throw new TimeoutException();
                    }
                    j = CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS - jElapsedRealtime2;
                }
            } finally {
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static int w(k20 k20Var) {
        int i = 1;
        int i2 = m20.b;
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setContentType(k20Var.a);
        builder.setFlags(k20Var.b);
        builder.setUsage(k20Var.c);
        AudioAttributes audioAttributesBuild = builder.build();
        audioAttributesBuild.getClass();
        int flags = audioAttributesBuild.getFlags();
        int usage = audioAttributesBuild.getUsage();
        if ((flags & 1) != 1) {
            if ((flags & 4) != 4) {
                switch (usage) {
                    case 0:
                    case 1:
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                    default:
                        i = 3;
                        break;
                    case 2:
                        i = 0;
                        break;
                    case 3:
                        i = 8;
                        break;
                    case 4:
                        i = 4;
                        break;
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        i = 5;
                        break;
                    case 6:
                        i = 2;
                        break;
                    case 11:
                        i = 10;
                        break;
                    case 13:
                        break;
                }
            } else {
                i = 6;
            }
        } else {
            i = 7;
        }
        if (i == Integer.MIN_VALUE) {
            return 3;
        }
        return i;
    }

    public static int x(ayb aybVar) {
        if (aybVar instanceof lf6) {
            return 1;
        }
        if (aybVar instanceof uie) {
            return 2;
        }
        if (!(aybVar instanceof vod)) {
            return aybVar instanceof kma ? 6 : 0;
        }
        int i = ((vod) aybVar).b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }

    public static boolean y(long j, long j2) {
        return (j & j2) != 0;
    }
}
