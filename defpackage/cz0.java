package defpackage;

import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector;

/* loaded from: classes2.dex */
public final /* synthetic */ class cz0 implements EventQueueCollector.IdleStateProvider, of3, lh7, kh7, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ cz0() {
        this.a = 10;
        this.b = true;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 1:
                y52 y52Var = (y52) obj;
                y52Var.d0 = new kp0(y52Var.d0.a, this.b);
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            default:
                m00 m00Var = (m00) obj;
                boolean zK = ete.K(m00Var);
                if (m00Var.d != null || zK) {
                    boolean z = this.b;
                    if (!zK) {
                        k10 k10VarA = m00Var.c().a();
                        k10VarA.n = z;
                        m00Var.d = new n10(k10VarA);
                        break;
                    } else {
                        k10 k10VarA2 = m00Var.b().d.d.a();
                        k10VarA2.n = z;
                        n10 n10Var = new n10(k10VarA2);
                        m00 m00VarJ = m00Var.b().d.j();
                        m00VarJ.d = n10Var;
                        o10 o10VarA = m00VarJ.a();
                        u00 u00VarA = m00Var.b().a();
                        u00VarA.e = o10VarA;
                        m00Var.r = new v00(u00VarA);
                        break;
                    }
                }
            case 5:
                m00 m00Var2 = (m00) obj;
                if (!this.b) {
                    m00Var2.i = g10.a;
                    break;
                } else {
                    m00Var2.i = g10.o;
                    break;
                }
            case 7:
                ((qza) obj).Y(this.b);
                break;
            case 8:
                ((qza) obj).q0(this.b);
                break;
            case 9:
                ((qza) obj).w(this.b);
                break;
            case 10:
                m00 m00Var3 = (m00) obj;
                boolean z2 = this.b;
                m00Var3.x = z2;
                if (m00Var3.r != null && m00Var3.b().d != null) {
                    m00 m00VarJ2 = m00Var3.b().d.j();
                    m00VarJ2.x = z2;
                    o10 o10VarA2 = m00VarJ2.a();
                    u00 u00VarA2 = m00Var3.b().a();
                    u00VarA2.e = o10VarA2;
                    m00Var3.r = new v00(u00VarA2);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 2:
                ((hya) obj).O(this.b);
                break;
            case 3:
                ((hya) obj).j(this.b);
                break;
            case 4:
                ((gya) obj).j(this.b);
                break;
            default:
                ((hya) obj).O(this.b);
                break;
        }
    }

    @Override // ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector.IdleStateProvider
    public boolean isIdle() {
        return CallAnalyticsSender.setIdle$lambda$0(this.b);
    }

    public /* synthetic */ cz0(boolean z, int i) {
        this.a = i;
        this.b = z;
    }
}
