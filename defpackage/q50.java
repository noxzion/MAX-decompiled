package defpackage;

import com.my.tracker.obfuscated.t;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import one.me.messages.list.ui.MessagesListWidget;
import ru.ok.android.externcalls.sdk.AudioSampleEnergyCalculator;
import ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManagerImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class q50 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q50(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = null;
        long j = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                qe4 qe4Var = (qe4) obj;
                qe4Var.getClass();
                int i = oze.a;
                g44 g44Var = ((h45) qe4Var.c).a.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1010, new no3(gdVarI, j));
                break;
            case 1:
                otf otfVar = (otf) obj;
                otfVar.getClass();
                int i2 = mze.a;
                f44 f44Var = ((g45) otfVar.b).a.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1010, new t34(fdVarP, j));
                break;
            case 2:
                ((AudioSampleEnergyCalculator) obj).lambda$onSample$0(j);
                break;
            case 3:
                t52 t52Var = (t52) obj;
                p62 p62Var = (p62) t52Var.d.remove(Long.valueOf(j));
                if (p62Var != null) {
                    ConcurrentHashMap concurrentHashMap = t52Var.c;
                    o62 o62Var = p62Var.c;
                    concurrentHashMap.remove(Long.valueOf(o62Var.l));
                    t52Var.b.remove(Long.valueOf(o62Var.l));
                    t52Var.e.remove(Long.valueOf(o62Var.a));
                }
                i22 i22Var = (i22) t52Var.f.remove(Long.valueOf(j));
                if (i22Var != null) {
                    ConcurrentHashMap concurrentHashMap2 = t52Var.g;
                    o62 o62Var2 = i22Var.b;
                    concurrentHashMap2.remove(Long.valueOf(o62Var2.a));
                    t97 t97Var = t52Var.C;
                    if (t97Var.getValue() != null) {
                        b92 b92Var = (b92) ((v72) t97Var.getValue());
                        b92Var.getClass();
                        xs7.E(b92Var.Z, null, null, new o82(b92Var, o62Var2.a, null), 3);
                    }
                }
                t52Var.h.remove(Long.valueOf(j));
                break;
            case 4:
                ((FeedbackListenerManagerImpl) obj).tryToRemoveOld(j);
                break;
            case 5:
                ((tg5) obj).k.F(j);
                break;
            case 6:
                ig6 ig6Var = ((MessagesListWidget) obj).B0;
                fg6 fg6Var = ig6Var.d;
                if (fg6Var != null && fg6Var.a == j) {
                    list = fg6Var.b;
                }
                ig6Var.a(new fg6(j, list));
                break;
            case 7:
                ((vhd) ((xw2) obj).c).o.F(j);
                break;
            default:
                ((t) obj).a(j);
                break;
        }
    }
}
