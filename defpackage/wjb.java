package defpackage;

import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class wjb implements yx4 {
    public static final HashMap o;
    public final yx4 a;
    public final fu1 b;
    public final xe6 c;

    static {
        HashMap map = new HashMap();
        o = map;
        map.put(1, ma0.i);
        map.put(8, ma0.g);
        map.put(6, ma0.f);
        map.put(5, ma0.e);
        map.put(4, ma0.d);
        map.put(0, ma0.h);
    }

    public wjb(fu1 fu1Var, yx4 yx4Var, xe6 xe6Var) {
        this.a = yx4Var;
        this.b = fu1Var;
        this.c = xe6Var;
    }

    @Override // defpackage.yx4
    public final boolean o(int i) {
        if (this.a.o(i)) {
            ma0 ma0Var = (ma0) o.get(Integer.valueOf(i));
            if (ma0Var != null) {
                Iterator it = this.c.k(VideoQualityQuirk.class).iterator();
                while (it.hasNext()) {
                    VideoQualityQuirk videoQualityQuirk = (VideoQualityQuirk) it.next();
                    if (videoQualityQuirk == null || !videoQualityQuirk.a(this.b, ma0Var) || ((videoQualityQuirk instanceof SurfaceProcessingQuirk) && ((SurfaceProcessingQuirk) videoQualityQuirk).b())) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.yx4
    public final zx4 r(int i) {
        if (o(i)) {
            return this.a.r(i);
        }
        return null;
    }
}
