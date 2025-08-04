package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.drawee.view.SimpleDraweeView;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class c06 extends whd {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c06(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        boolean z;
        switch (this.b) {
            case 0:
                ((AtomicBoolean) this.c).set(((j2b) ((g2b) w4Var.c(g2b.class))).a.g.getBoolean("app.debug.fresco", false));
                j06 j06Var = j06.a;
                Context context = (Context) w4Var.c(Context.class);
                hr6 hr6Var = (hr6) w4Var.c(hr6.class);
                x4a x4aVar = (x4a) w4Var.c(x4a.class);
                final AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                List<wm4> listSingletonList = Collections.singletonList(new bk7());
                m75.a = new g06();
                m75.a.j(atomicBoolean.get() ? 2 : 6);
                n06.a = new y76(11);
                kv2 kv2Var = new kv2();
                ydc ydcVar = new ydc(7, false);
                ydcVar.c = new o3e() { // from class: h06
                    @Override // defpackage.o3e
                    public final Object get() {
                        return Boolean.valueOf(atomicBoolean.get());
                    }
                };
                ydcVar.o = kv2Var;
                for (wm4 wm4Var : listSingletonList) {
                    if (((ArrayList) ydcVar.b) == null) {
                        ydcVar.b = new ArrayList();
                    }
                    ((ArrayList) ydcVar.b).add(wm4Var);
                }
                duf dufVar = new duf(ydcVar);
                n06.s();
                if (!a06.b) {
                    a06.b = true;
                } else if (m75.a.i(5)) {
                    m75.a.w(a06.class.getSimpleName(), "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
                }
                wx3.g = true;
                synchronized (kjd.class) {
                    z = kjd.b != null;
                }
                if (!z) {
                    n06.s();
                    try {
                        try {
                            try {
                                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, context);
                            } catch (IllegalAccessException unused) {
                                kjd.A(new smc(17));
                            } catch (NoSuchMethodException unused2) {
                                kjd.A(new smc(17));
                            }
                        } catch (ClassNotFoundException unused3) {
                            kjd.A(new smc(17));
                        } catch (InvocationTargetException unused4) {
                            kjd.A(new smc(17));
                        }
                        n06.s();
                    } catch (Throwable th) {
                        n06.s();
                        throw th;
                    }
                }
                Context applicationContext = context.getApplicationContext();
                synchronized (ir6.class) {
                    try {
                        if (ir6.p != null && m75.a.i(5)) {
                            m75.a.w(ir6.class.getSimpleName(), "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
                        }
                        ir6.p = new ir6(hr6Var);
                    } finally {
                    }
                }
                n06.s();
                zwa zwaVar = new zwa(applicationContext, dufVar);
                a06.a = zwaVar;
                SimpleDraweeView.A0 = zwaVar;
                n06.s();
                n06.s();
                ir6 ir6VarG = ir6.g();
                Resources resources = context.getResources();
                bd4 bd4VarD = bd4.d();
                h54 h54VarA = ir6VarG.a();
                ir6VarG.b.v.getClass();
                i06 i06Var = new i06(x4aVar.a());
                qe4 qe4VarD = ir6VarG.d();
                zy zyVar = (zy) dufVar.a;
                o3e o3eVar = new o3e() { // from class: h06
                    @Override // defpackage.o3e
                    public final Object get() {
                        return Boolean.valueOf(atomicBoolean.get());
                    }
                };
                kv2Var.a = resources;
                kv2Var.b = bd4VarD;
                kv2Var.c = h54VarA;
                kv2Var.o = i06Var;
                kv2Var.X = qe4VarD;
                kv2Var.Y = zyVar;
                kv2Var.Z = o3eVar;
                return j06Var;
            case 1:
                return new en0((gvf) this.c, w4Var.d(fr6.class), w4Var.d(ir6.class));
            default:
                return new i03((Context) w4Var.c(Context.class), (cg4) ((t97) this.c).getValue(), (we5) w4Var.c(we5.class));
        }
    }
}
