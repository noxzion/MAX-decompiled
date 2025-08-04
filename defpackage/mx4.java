package defpackage;

import android.media.MediaCodec;
import android.util.Range;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;

/* loaded from: classes.dex */
public final /* synthetic */ class mx4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xx4 b;
    public final /* synthetic */ long c;

    public /* synthetic */ mx4(xx4 xx4Var, long j, int i) {
        this.a = i;
        this.b = xx4Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xx4 xx4Var = this.b;
                switch (hr1.t(xx4Var.D)) {
                    case 0:
                    case 2:
                    case 3:
                    case 5:
                    case 7:
                        return;
                    case 1:
                        long j = this.c;
                        e07.I(j);
                        xx4Var.o.addLast(Range.create(Long.valueOf(j), Long.MAX_VALUE));
                        xx4Var.i(3);
                        return;
                    case 4:
                        xx4Var.i(6);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(me4.r(xx4Var.D)));
                }
            default:
                xx4 xx4Var2 = this.b;
                long j2 = this.c;
                switch (hr1.t(xx4Var2.D)) {
                    case 0:
                        xx4Var2.w = null;
                        e07.I(j2);
                        try {
                            if (xx4Var2.z) {
                                xx4Var2.h();
                            }
                            xx4Var2.t = Range.create(Long.valueOf(j2), Long.MAX_VALUE);
                            xx4Var2.e.start();
                            ex4 ex4Var = xx4Var2.f;
                            if (ex4Var instanceof tx4) {
                                ((tx4) ex4Var).a(true);
                            }
                            xx4Var2.i(2);
                            return;
                        } catch (MediaCodec.CodecException e) {
                            xx4Var2.b(1, e.getMessage(), e);
                            return;
                        }
                    case 1:
                    case 4:
                    case 7:
                        return;
                    case 2:
                        xx4Var2.w = null;
                        Range range = (Range) xx4Var2.o.removeLast();
                        e07.p("There should be a \"pause\" before \"resume\"", range != null && ((Long) range.getUpper()).longValue() == Long.MAX_VALUE);
                        Long l = (Long) range.getLower();
                        long jLongValue = l.longValue();
                        xx4Var2.o.addLast(Range.create(l, Long.valueOf(j2)));
                        e07.I(j2);
                        e07.I(j2 - jLongValue);
                        if ((xx4Var2.c || xf4.a.j(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!xx4Var2.c || xf4.a.j(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null)) {
                            xx4Var2.e.setParameters(wn6.g(0, "drop-input-frames"));
                            ex4 ex4Var2 = xx4Var2.f;
                            if (ex4Var2 instanceof tx4) {
                                ((tx4) ex4Var2).a(true);
                            }
                        }
                        if (xx4Var2.c) {
                            xx4Var2.g();
                        }
                        xx4Var2.i(2);
                        return;
                    case 3:
                    case 5:
                        xx4Var2.i(5);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(me4.r(xx4Var2.D)));
                }
        }
    }
}
