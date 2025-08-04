package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.LruCache;
import android.util.Range;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class r3f extends u2 implements q3f {
    public static final sr1 o = new sr1(16);
    public final MediaCodecInfo.VideoCapabilities c;

    public r3f(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodecInfo.CodecCapabilities) this.b).getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.c = videoCapabilities;
    }

    public static r3f Z1(ib0 ib0Var) throws Throwable {
        MediaCodecInfo mediaCodecInfo;
        MediaCodec mediaCodecCreateEncoderByType;
        LruCache lruCache = m13.a;
        String str = ib0Var.a;
        LruCache lruCache2 = m13.a;
        synchronized (lruCache2) {
            mediaCodecInfo = (MediaCodecInfo) lruCache2.get(str);
        }
        if (mediaCodecInfo == null) {
            try {
                try {
                    mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
                } catch (Throwable th) {
                    th = th;
                    mediaCodecCreateEncoderByType = null;
                }
                try {
                    MediaCodecInfo codecInfo = mediaCodecCreateEncoderByType.getCodecInfo();
                    synchronized (lruCache2) {
                        lruCache2.put(str, codecInfo);
                    }
                    mediaCodecCreateEncoderByType.release();
                    mediaCodecInfo = codecInfo;
                } catch (Throwable th2) {
                    th = th2;
                    if (mediaCodecCreateEncoderByType != null) {
                        mediaCodecCreateEncoderByType.release();
                    }
                    throw th;
                }
            } catch (IOException | IllegalArgumentException e) {
                throw new InvalidConfigException(e);
            }
        }
        return new r3f(mediaCodecInfo, ib0Var.a);
    }

    @Override // defpackage.q3f
    public final boolean A1(int i, int i2) {
        return this.c.isSizeSupported(i, i2);
    }

    @Override // defpackage.q3f
    public final Range E1() {
        return this.c.getSupportedHeights();
    }

    @Override // defpackage.q3f
    public final int a1() {
        return this.c.getWidthAlignment();
    }

    @Override // defpackage.q3f
    public final Range b1() {
        return this.c.getBitrateRange();
    }

    @Override // defpackage.q3f
    public final boolean h1() {
        return true;
    }

    @Override // defpackage.q3f
    public final Range r1(int i) {
        try {
            return this.c.getSupportedWidthsFor(i);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // defpackage.q3f
    public final Range v1(int i) {
        try {
            return this.c.getSupportedHeightsFor(i);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // defpackage.q3f
    public final int w1() {
        return this.c.getHeightAlignment();
    }

    @Override // defpackage.q3f
    public final Range x1() {
        return this.c.getSupportedWidths();
    }
}
