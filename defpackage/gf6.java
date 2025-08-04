package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class gf6 implements wh6, i83, dld, x89, of3, h67, b38, vu9, gw3, Provider {
    public final /* synthetic */ int a;
    public static final gf6 b = new gf6(1);
    public static final int[] c = {8, 13, 11, 2, 0, 1, 7};
    public static final gf6 o = new gf6(3);
    public static final gf6 X = new gf6(4);

    public /* synthetic */ gf6(int i) {
        this.a = i;
    }

    public static void g(ArrayList arrayList, int i) {
        if (xie.v(i, 0, 7, c) == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    public static File j(Context context, x3a x3aVar) {
        File fileK = k(context);
        h2g.t(fileK);
        return ng5.N(fileK, ((String) x3aVar.b) + '_' + System.currentTimeMillis() + ".bin");
    }

    public static File k(Context context) {
        String str;
        String strB = xs7.B();
        if (strB.equals(context.getPackageName())) {
            str = "tracer";
        } else {
            str = "tracer-" + Uri.encode(strB.replace(':', '-'));
        }
        return new File(context.getCacheDir(), str);
    }

    @Override // defpackage.b38
    public MediaCodecInfo a(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
    }

    @Override // defpackage.b38
    public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // defpackage.b38
    public boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // defpackage.vu9
    public yu9 call() {
        return new bv9();
    }

    @Override // defpackage.b38
    public int d() {
        return MediaCodecList.getCodecCount();
    }

    @Override // defpackage.b38
    public boolean e() {
        return false;
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        lk lkVar = new lk();
        lkVar.c = "";
        int iK = jjd.K(ws8Var);
        for (int i = 0; i < iK; i++) {
            String strM = jjd.M(ws8Var);
            strM.getClass();
            switch (strM) {
                case "description":
                    lkVar.c = jjd.M(ws8Var);
                    break;
                case "name":
                    lkVar.b = jjd.M(ws8Var);
                    break;
                case "botId":
                    lkVar.a = jjd.J(ws8Var, 0L);
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        return new xo0(lkVar);
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new eye(1);
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(eo0.class, Executor.class)));
    }

    public void i(jx4 jx4Var) {
        p70 p70Var = p70.a;
        x57 x57Var = (x57) jx4Var;
        x57Var.a(bk0.class, p70Var);
        x57Var.a(r80.class, p70Var);
        s70 s70Var = s70.a;
        x57Var.a(vn7.class, s70Var);
        x57Var.a(x90.class, s70Var);
        q70 q70Var = q70.a;
        x57Var.a(d03.class, q70Var);
        x57Var.a(y80.class, q70Var);
        o70 o70Var = o70.a;
        x57Var.a(ld.class, o70Var);
        x57Var.a(j80.class, o70Var);
        r70 r70Var = r70.a;
        x57Var.a(pn7.class, r70Var);
        x57Var.a(w90.class, r70Var);
        t70 t70Var = t70.a;
        x57Var.a(ph9.class, t70Var);
        x57Var.a(aa0.class, t70Var);
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) {
        if (m67Var.peek() == 0) {
            return null;
        }
        m67Var.z();
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 11:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    public gf6(bd4 bd4Var) {
        this.a = 6;
    }
}
