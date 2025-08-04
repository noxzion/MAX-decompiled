package defpackage;

import android.graphics.Bitmap;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.fresco.middleware.HasExtraData;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class h24 extends rd4 {
    public final z4b c;
    public final c5b d;
    public final gq6 e;
    public boolean f;
    public final w37 g;
    public int h;
    public final /* synthetic */ i24 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h24(i24 i24Var, ah0 ah0Var, z4b z4bVar, boolean z, int i) {
        super(ah0Var);
        this.i = i24Var;
        this.c = z4bVar;
        ji0 ji0Var = (ji0) z4bVar;
        this.d = ji0Var.c;
        this.e = ji0Var.a.h;
        this.g = new w37(i24Var.b, new ph0(this, i24Var, i, 4));
        ji0Var.a(new g24(this, z));
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void d() {
        p();
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void f(Throwable th) {
        q(th);
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) {
        ax4 ax4Var = (ax4) obj;
        n06.s();
        boolean zA = ah0.a(i);
        z4b z4bVar = this.c;
        if (zA) {
            if (ax4Var == null) {
                ji0 ji0Var = (ji0) z4bVar;
                hhd.f(ji0Var.Y.get("cached_value_found"), Boolean.TRUE);
                ji0Var.A0.v.getClass();
                q(new ExceptionWithNoStacktrace("Encoded image is null."));
                return;
            }
            if (!ax4Var.e0()) {
                q(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                return;
            }
        }
        if (u(ax4Var, i)) {
            boolean zL = ah0.l(i, 4);
            if (zA || zL || ((ji0) z4bVar).f()) {
                this.g.c();
            }
        }
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void j(float f) {
        super.j(f * 0.99f);
    }

    public final at6 m(b13 b13Var, long j, tjb tjbVar, boolean z, String str, String str2, String str3, String str4) {
        Map extras;
        Object obj;
        String string = null;
        if (!this.d.i(this.c, "DecodeProducer")) {
            return null;
        }
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(((et6) tjbVar).b);
        String strValueOf3 = String.valueOf(z);
        if (b13Var != null && (extras = b13Var.getExtras()) != null && (obj = extras.get(HasExtraData.KEY_NON_FATAL_DECODE_ERROR)) != null) {
            string = obj.toString();
        }
        String str5 = string;
        if (!(b13Var instanceof CloseableStaticBitmap)) {
            HashMap map = new HashMap(7);
            map.put("queueTime", strValueOf);
            map.put("hasGoodQuality", strValueOf2);
            map.put("isFinal", strValueOf3);
            map.put("encodedImageSize", str2);
            map.put("imageFormat", str);
            map.put("requestedImageSize", str3);
            map.put("sampleSize", str4);
            if (str5 != null) {
                map.put(HasExtraData.KEY_NON_FATAL_DECODE_ERROR, str5);
            }
            return new at6(map);
        }
        Bitmap underlyingBitmap = ((CloseableStaticBitmap) b13Var).getUnderlyingBitmap();
        String str6 = underlyingBitmap.getWidth() + "x" + underlyingBitmap.getHeight();
        HashMap map2 = new HashMap(8);
        map2.put("bitmapSize", str6);
        map2.put("queueTime", strValueOf);
        map2.put("hasGoodQuality", strValueOf2);
        map2.put("isFinal", strValueOf3);
        map2.put("encodedImageSize", str2);
        map2.put("imageFormat", str);
        map2.put("requestedImageSize", str3);
        map2.put("sampleSize", str4);
        int byteCount = underlyingBitmap.getByteCount();
        StringBuilder sb = new StringBuilder();
        sb.append(byteCount);
        map2.put("byteCount", sb.toString());
        if (str5 != null) {
            map2.put(HasExtraData.KEY_NON_FATAL_DECODE_ERROR, str5);
        }
        return new at6(map2);
    }

    public abstract int n(ax4 ax4Var);

    public abstract et6 o();

    public final void p() {
        s(true);
        this.b.c();
    }

    public final void q(Throwable th) {
        s(true);
        this.b.e(th);
    }

    public final b13 r(ax4 ax4Var, int i, tjb tjbVar) {
        i24 i24Var = this.i;
        i24Var.getClass();
        return i24Var.c.a(ax4Var, i, tjbVar, this.e);
    }

    public final void s(boolean z) {
        ax4 ax4Var;
        synchronized (this) {
            if (z) {
                if (!this.f) {
                    this.b.i(1.0f);
                    this.f = true;
                    w37 w37Var = this.g;
                    synchronized (w37Var) {
                        ax4Var = w37Var.e;
                        w37Var.e = null;
                        w37Var.f = 0;
                    }
                    ax4.d(ax4Var);
                }
            }
        }
    }

    public final void t(ax4 ax4Var, b13 b13Var, int i) {
        ax4Var.n0();
        Integer numValueOf = Integer.valueOf(ax4Var.Y);
        ji0 ji0Var = (ji0) this.c;
        ji0Var.putExtra(HasExtraData.KEY_ENCODED_WIDTH, numValueOf);
        ax4Var.n0();
        ji0Var.putExtra(HasExtraData.KEY_ENCODED_HEIGHT, Integer.valueOf(ax4Var.Z));
        ji0Var.putExtra(HasExtraData.KEY_ENCODED_SIZE, Integer.valueOf(ax4Var.o()));
        ax4Var.n0();
        ji0Var.putExtra(HasExtraData.KEY_COLOR_SPACE, ax4Var.y0);
        if (b13Var instanceof CloseableStaticBitmap) {
            ji0Var.putExtra(HasExtraData.KEY_BITMAP_CONFIG, String.valueOf(((CloseableStaticBitmap) b13Var).getUnderlyingBitmap().getConfig()));
        }
        if (b13Var != null) {
            b13Var.putExtras(ji0Var.Y);
        }
        ji0Var.putExtra(HasExtraData.KEY_LAST_SCAN_NUMBER, Integer.valueOf(i));
    }

    public abstract boolean u(ax4 ax4Var, int i);
}
