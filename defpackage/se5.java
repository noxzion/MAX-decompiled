package defpackage;

import android.util.SparseBooleanArray;

/* loaded from: classes.dex */
public final /* synthetic */ class se5 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ se5(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.b = z;
        this.X = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ue5) this.c).a((kc9) this.o, this.b, (ec9) this.X);
                break;
            case 1:
                ((sn1) this.c).b(this.o);
                if (this.b) {
                    ((ch7) this.X).cancel(true);
                    break;
                }
                break;
            case 2:
                ((ue) this.c).j((kc8) this.o, (og0) this.X, this.b);
                break;
            default:
                md8 md8Var = (md8) ((ud) this.c).o;
                qza qzaVar = md8Var.f.s;
                am7.B(qzaVar, (jc8) this.o);
                int playbackState = qzaVar.getPlaybackState();
                if (playbackState == 1) {
                    if (qzaVar.t1(2)) {
                        qzaVar.prepare();
                    }
                } else if (playbackState == 4 && qzaVar.t1(4)) {
                    qzaVar.E();
                }
                boolean z = this.b;
                if (z && qzaVar.t1(1)) {
                    qzaVar.play();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i : new int[]{31, 2}) {
                    oyb.k(!false);
                    sparseBooleanArray.append(i, true);
                }
                if (z) {
                    oyb.k(!false);
                    sparseBooleanArray.append(1, true);
                }
                oyb.k(!false);
                md8Var.f.p((ic8) this.X);
                break;
        }
    }

    public /* synthetic */ se5(ue ueVar, kc8 kc8Var, og0 og0Var, boolean z) {
        this.a = 2;
        this.c = ueVar;
        this.o = kc8Var;
        this.X = og0Var;
        this.b = z;
    }

    public /* synthetic */ se5(sn1 sn1Var, vn1 vn1Var) {
        this.a = 1;
        this.c = sn1Var;
        this.o = null;
        this.b = true;
        this.X = vn1Var;
    }
}
