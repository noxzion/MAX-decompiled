package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.media3.muxer.Muxer$MuxerException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class pz5 implements yc9 {
    public static final e8c w0;
    public static final e8c x0;
    public oz5 X;
    public boolean Y;
    public boolean Z;
    public final MediaMuxer a;
    public final long b;
    public final HashMap c = new HashMap();
    public final HashMap o = new HashMap();

    static {
        ts6 ts6Var = new ts6(4);
        ts6Var.b("video/avc", "video/3gpp", "video/mp4v-es");
        int i = oze.a;
        if (i >= 24) {
            ts6Var.a("video/hevc");
        }
        if (i >= 34) {
            ts6Var.a("video/av01");
        }
        w0 = ts6Var.j();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        e07.n(3, objArr);
        x0 = ws6.h(3, objArr);
    }

    public pz5(MediaMuxer mediaMuxer, long j) {
        this.a = mediaMuxer;
        this.b = oze.S(j);
    }

    public static void a(MediaMuxer mediaMuxer) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            mediaMuxer.stop();
        } catch (RuntimeException e) {
            if (oze.a < 30) {
                try {
                    Field declaredField = MediaMuxer.class.getDeclaredField("MUXER_STATE_STOPPED");
                    declaredField.setAccessible(true);
                    Integer num = (Integer) declaredField.get(mediaMuxer);
                    num.getClass();
                    Field declaredField2 = MediaMuxer.class.getDeclaredField("mState");
                    declaredField2.setAccessible(true);
                    declaredField2.set(mediaMuxer, num);
                } catch (Exception unused) {
                }
            }
            throw e;
        }
    }

    @Override // defpackage.yc9
    public final void close() throws Muxer$MuxerException {
        if (this.Z) {
            return;
        }
        boolean z = this.Y;
        MediaMuxer mediaMuxer = this.a;
        if (!z) {
            try {
                mediaMuxer.start();
                this.Y = true;
            } catch (RuntimeException e) {
                throw new Muxer$MuxerException("Failed to start the muxer", e);
            }
        }
        if (this.b != -9223372036854775807L && this.X != null) {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo.set(0, 0, this.b, 4);
            oz5 oz5Var = this.X;
            oz5Var.getClass();
            j(oz5Var, ByteBuffer.allocateDirect(0), bufferInfo);
        }
        this.Y = false;
        try {
            try {
                a(mediaMuxer);
            } catch (RuntimeException e2) {
                throw new Muxer$MuxerException("Failed to stop the MediaMuxer", e2);
            }
        } finally {
            mediaMuxer.release();
            this.Z = true;
        }
    }

    @Override // defpackage.yc9
    public final void h(x29 x29Var) {
        if (x29Var instanceof u79) {
            u79 u79Var = (u79) x29Var;
            this.a.setLocation(u79Var.a, u79Var.b);
        }
    }

    @Override // defpackage.yc9
    public final void j(oz5 oz5Var, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws Muxer$MuxerException {
        long j = bufferInfo.presentationTimeUs;
        long j2 = this.b;
        if (j2 == -9223372036854775807L || oz5Var != this.X || j <= j2) {
            boolean z = this.Y;
            HashMap map = this.o;
            MediaMuxer mediaMuxer = this.a;
            if (!z) {
                if (oze.a < 30 && j < 0) {
                    map.put(oz5Var, Long.valueOf(-j));
                }
                try {
                    mediaMuxer.start();
                    this.Y = true;
                } catch (RuntimeException e) {
                    throw new Muxer$MuxerException("Failed to start the muxer", e);
                }
            }
            long jLongValue = map.containsKey(oz5Var) ? ((Long) map.get(oz5Var)).longValue() : 0L;
            long j3 = j + jLongValue;
            HashMap map2 = this.c;
            long jLongValue2 = map2.containsKey(oz5Var) ? ((Long) map2.get(oz5Var)).longValue() : 0L;
            boolean z2 = oze.a > 24 || j3 >= jLongValue2;
            StringBuilder sbK = hr1.k(j3, "Samples not in presentation order (", " < ");
            sbK.append(jLongValue2);
            sbK.append(") unsupported on this API version");
            oyb.j(sbK.toString(), z2);
            map2.put(oz5Var, Long.valueOf(j3));
            boolean z3 = jLongValue == 0 || j3 >= jLongValue2;
            StringBuilder sbK2 = hr1.k(j3, "Samples not in presentation order (", " < ");
            sbK2.append(jLongValue2);
            sbK2.append(") unsupported when using negative PTS workaround");
            oyb.j(sbK2.toString(), z3);
            bufferInfo.set(bufferInfo.offset, bufferInfo.size, j3, bufferInfo.flags);
            try {
                oyb.k(oz5Var instanceof oz5);
                mediaMuxer.writeSampleData(oz5Var.a, byteBuffer, bufferInfo);
            } catch (RuntimeException e2) {
                StringBuilder sbK3 = hr1.k(j3, "Failed to write sample for presentationTimeUs=", ", size=");
                sbK3.append(bufferInfo.size);
                throw new Muxer$MuxerException(sbK3.toString(), e2);
            }
        }
    }

    @Override // defpackage.yc9
    public final oz5 s(xu5 xu5Var) throws Muxer$MuxerException {
        MediaFormat mediaFormatCreateAudioFormat;
        int i = xu5Var.w;
        String str = xu5Var.n;
        str.getClass();
        boolean zK = c49.k(str);
        MediaMuxer mediaMuxer = this.a;
        if (zK) {
            mediaFormatCreateAudioFormat = MediaFormat.createVideoFormat(str, xu5Var.t, xu5Var.u);
            iu7.H(mediaFormatCreateAudioFormat, xu5Var.A);
            try {
                mediaMuxer.setOrientationHint(i);
            } catch (RuntimeException e) {
                throw new Muxer$MuxerException(wn6.h(i, "Failed to set orientation hint with rotationDegrees="), e);
            }
        } else {
            mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, xu5Var.C, xu5Var.B);
            String str2 = xu5Var.d;
            if (str2 != null) {
                mediaFormatCreateAudioFormat.setString("language", str2);
            }
        }
        iu7.X(mediaFormatCreateAudioFormat, xu5Var.q);
        try {
            oz5 oz5Var = new oz5(mediaMuxer.addTrack(mediaFormatCreateAudioFormat));
            if (zK) {
                this.X = oz5Var;
            }
            return oz5Var;
        } catch (RuntimeException e2) {
            throw new Muxer$MuxerException("Failed to add track with format=" + xu5Var, e2);
        }
    }
}
