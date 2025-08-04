package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class x34 implements kh7, lh7, v1b, j26, y48, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ x34(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        qza qzaVar = (qza) obj;
        switch (this.a) {
            case 7:
                qzaVar.g0(this.b);
                break;
            case 8:
                qzaVar.N(this.b);
                break;
            case 9:
                qzaVar.setRepeatMode(this.b);
                break;
            default:
                qzaVar.I0(this.b);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        Bitmap bitmap = (Bitmap) ((List) obj).get(this.b);
        return bitmap == null ? hx7.a : ax7.e(bitmap);
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) {
        if (o48Var.isConnected()) {
            r38 r38Var = o48Var.a;
            r38Var.getClass();
            oyb.k(Looper.myLooper() == r38Var.X.getLooper());
            r38Var.o.getClass();
            bs6 bs6VarA = p38.a();
            bs6VarA.c(new wg1(o48Var, bs6VarA, this.b, 13), lh4.a);
        }
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        int i = this.b;
        switch (this.a) {
            case 0:
                ((n35) obj).getClass();
                udd.q("n35", "onDroppedVideoFrames: " + i);
                break;
            case 1:
                ((gya) obj).onRepeatModeChanged(i);
                break;
            case 2:
                ((hya) obj).onRepeatModeChanged(i);
                break;
            default:
                ((hya) obj).onRepeatModeChanged(i);
                break;
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return this.b < ((List) obj).size();
    }

    public /* synthetic */ x34(int i, v1d v1dVar, Bundle bundle) {
        this.a = 6;
        this.b = i;
    }

    public /* synthetic */ x34(fd fdVar, int i, long j) {
        this.a = 0;
        this.b = i;
    }
}
