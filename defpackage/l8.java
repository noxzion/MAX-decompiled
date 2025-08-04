package defpackage;

import android.content.Context;
import android.net.Uri;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class l8 extends b97 implements s16 {
    public final /* synthetic */ int a;
    public static final l8 b = new l8(0, 0);
    public static final l8 c = new l8(0, 1);
    public static final l8 o = new l8(0, 2);
    public static final l8 X = new l8(0, 3);
    public static final l8 Y = new l8(0, 4);
    public static final l8 Z = new l8(0, 5);
    public static final l8 w0 = new l8(0, 6);
    public static final l8 x0 = new l8(0, 7);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l8(int i, int i2) {
        super(i);
        this.a = i2;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        String str;
        boolean z = false;
        switch (this.a) {
            case 0:
                kxb.a.getClass();
                return Integer.valueOf(kxb.b.g(2147418112) + 65536);
            case 1:
                nne nneVar = nne.a;
                Object obj = nne.c().get(hwf.a);
                di4 di4Var = obj instanceof di4 ? (di4) obj : null;
                return di4Var == null ? new di4(new lv1(14, z)) : di4Var;
            case 2:
                Context context = nne.d;
                Context context2 = context != null ? context : null;
                String strB = xs7.B();
                if (strB.equals(context2.getPackageName())) {
                    str = "tracer";
                } else {
                    str = "tracer-" + Uri.encode(strB.replace(':', '-'));
                }
                return new dp4(ng5.N(new File(context2.getCacheDir(), str), "drops.json"));
            case 3:
                Context context3 = nne.d;
                if (context3 == null) {
                    context3 = null;
                }
                nne nneVar2 = nne.a;
                Object obj2 = nne.c().get(xie.a);
                cu3 cu3Var = obj2 instanceof cu3 ? (cu3) obj2 : null;
                if (cu3Var == null) {
                    cu3Var = new cu3(new b2b(13));
                }
                StringBuilder sbM = hr1.m("TracerSDK/1.1.1 App/", context3.getPackageName(), " ");
                String property = System.getProperty("http.agent");
                if (property == null) {
                    property = "Dalvik/Unknown (Linux; U; Android Unknown; Device Unknown Build/Unknown)";
                }
                sbM.append(property);
                return new tm6(cu3Var.b, context3, sbM.toString());
            case 4:
                nne nneVar3 = nne.a;
                Object obj3 = nne.c().get(xie.a);
                if ((obj3 instanceof cu3 ? (cu3) obj3 : null) == null) {
                    new b2b(13).s();
                }
                return Executors.newSingleThreadExecutor(new ig(1));
            case 5:
                nne nneVar4 = nne.a;
                Object obj4 = nne.c().get(xie.a);
                if ((obj4 instanceof cu3 ? (cu3) obj4 : null) == null) {
                    new b2b(13).s();
                }
                return Executors.newCachedThreadPool(new v93(4, new AtomicInteger(0)));
            case 6:
                return Long.valueOf(Os.sysconf(OsConstants._SC_CLK_TCK));
            default:
                return Long.valueOf(Os.sysconf(OsConstants._SC_NPROCESSORS_CONF));
        }
    }
}
