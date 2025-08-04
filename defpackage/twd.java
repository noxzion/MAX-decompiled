package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class twd extends jgd {
    public final /* synthetic */ int X = 1;
    public final u16 Y;
    public final Object Z;
    public final n26 w0;

    public twd(ExecutorService executorService, hzb hzbVar, e98 e98Var, u5b u5bVar) {
        super(executorService);
        this.Z = hzbVar;
        this.Y = e98Var;
        this.w0 = u5bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jgd
    /* renamed from: H */
    public final void r(chd chdVar, int i) {
        switch (this.X) {
            case 0:
                super.r(chdVar, i);
                if (chdVar instanceof ftc) {
                    ((ftc) chdVar).d(this.Y);
                }
                if (chdVar instanceof dud) {
                    dud dudVar = (dud) chdVar;
                    dudVar.M0.setOnTouchListener(new wd1(dudVar, (u16) this.w0));
                    u16 u16Var = (u16) this.Z;
                    View view = dudVar.a;
                    if (u16Var == null) {
                        view.setOnLongClickListener(null);
                        break;
                    } else {
                        view.setOnLongClickListener(new eb1(dudVar, 8, u16Var));
                        break;
                    }
                }
                break;
            default:
                pg7 pg7Var = (pg7) C(i);
                fzb fzbVar = pg7Var instanceof fzb ? (fzb) pg7Var : null;
                if (fzbVar != null) {
                    gzb gzbVar = chdVar instanceof gzb ? (gzb) chdVar : null;
                    if (gzbVar != null) {
                        gzbVar.A(fzbVar);
                        a24.Z(gzbVar.a, 300L, new xv5(this.Y, 24, fzbVar));
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public long k(int i) {
        switch (this.X) {
            case 1:
                return ((pg7) C(i)).getItemId();
            default:
                return super.k(i);
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public int l(int i) {
        switch (this.X) {
            case 1:
                return ((pg7) C(i)).getL0();
            default:
                return super.l(i);
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final /* bridge */ /* synthetic */ void r(b7c b7cVar, int i) {
        switch (this.X) {
            case 0:
                r((chd) b7cVar, i);
                break;
            default:
                r((chd) b7cVar, i);
                break;
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        switch (this.X) {
            case 0:
                Continuation continuation = null;
                if (i == rca.g) {
                    return new rwd(new n7d(viewGroup.getContext(), null));
                }
                if (i != rca.m && i != rca.h) {
                    if (i == rca.s) {
                        TextView textView = new TextView(viewGroup.getContext());
                        float f = 16;
                        textView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), textView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), textView.getPaddingBottom());
                        nte.t.b(textView, yq4.b);
                        urd.B(new y9(3, continuation, 26), textView);
                        return new rx0(textView, 17);
                    }
                    if (i == rca.r) {
                        return new dud(viewGroup.getContext());
                    }
                    String name = twd.class.getName();
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.Z, name, wn6.h(i, "unknown item viewType: "), null);
                    }
                    return new rx0(new View(viewGroup.getContext()), 18);
                }
                return new swd(viewGroup.getContext());
            default:
                int i2 = thc.a;
                hzb hzbVar = (hzb) this.Z;
                if (i != i2) {
                    return new gzb(viewGroup.getContext(), hzbVar);
                }
                Context context = viewGroup.getContext();
                u5b u5bVar = new u5b(4, this);
                ImageView imageView = new ImageView(context);
                int iX = a24.X(hzbVar.a() * dh4.c().getDisplayMetrics().density);
                imageView.setLayoutParams(new n6c(iX, iX));
                a24.Z(imageView, 300L, new q6(19, u5bVar));
                urd.B(new ey6(iX, null, 1), imageView);
                return new rx0(imageView, 10);
        }
    }

    public twd(ExecutorService executorService, wwd wwdVar, wwd wwdVar2, wwd wwdVar3) {
        super(executorService);
        this.Y = wwdVar;
        this.Z = wwdVar2;
        this.w0 = wwdVar3;
    }
}
