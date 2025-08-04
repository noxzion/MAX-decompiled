package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes2.dex */
public final /* synthetic */ class u85 implements j26, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u85(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        boolean z = this.c;
        long j = this.b;
        Throwable th = (Throwable) obj;
        switch (this.a) {
            case 2:
                Locale locale = Locale.ENGLISH;
                udd.s("l95", "markAsFavorite: failed for setId=" + j + " favorite=" + z, th);
                break;
            default:
                Locale locale2 = Locale.ENGLISH;
                udd.s("fa5", "markAsFavorite: failed for stickerId=" + j + " favorite=" + z, th);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                final ha5 ha5Var = (ha5) obj;
                final long j = this.b;
                final boolean z = this.c;
                final int i = 0;
                return new y63(1, new j6() { // from class: v85
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i) {
                            case 0:
                                ha5 ha5Var2 = (ha5) ha5Var;
                                aec aecVar = ha5Var2.a;
                                aecVar.c();
                                try {
                                    ArrayList arrayListC = ha5Var2.c();
                                    boolean z2 = z;
                                    long j2 = j;
                                    if (z2) {
                                        if (arrayListC.indexOf(Long.valueOf(j2)) == -1) {
                                            arrayListC.add(0, Long.valueOf(j2));
                                            ha5Var2.a(arrayListC);
                                        }
                                    } else if (arrayListC.remove(Long.valueOf(j2))) {
                                        ha5Var2.a(arrayListC);
                                    }
                                    aecVar.r();
                                    return;
                                } finally {
                                    aecVar.l();
                                }
                            default:
                                y95 y95Var = (y95) ha5Var;
                                aec aecVar2 = y95Var.a;
                                aecVar2.c();
                                try {
                                    ArrayList arrayListC2 = y95Var.c();
                                    boolean z3 = z;
                                    long j3 = j;
                                    if (z3) {
                                        if (arrayListC2.indexOf(Long.valueOf(j3)) == -1) {
                                            arrayListC2.add(0, Long.valueOf(j3));
                                            y95Var.a(arrayListC2);
                                        }
                                    } else if (arrayListC2.remove(Long.valueOf(j3))) {
                                        y95Var.a(arrayListC2);
                                    }
                                    aecVar2.r();
                                    return;
                                } finally {
                                    aecVar2.l();
                                }
                        }
                    }
                });
            case 1:
                return new w63(((p95) obj).a(), 2, new u85(3, this.b, this.c));
            default:
                final y95 y95Var = (y95) obj;
                final long j2 = this.b;
                final boolean z2 = this.c;
                final int i2 = 1;
                return new y63(1, new j6() { // from class: v85
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i2) {
                            case 0:
                                ha5 ha5Var2 = (ha5) y95Var;
                                aec aecVar = ha5Var2.a;
                                aecVar.c();
                                try {
                                    ArrayList arrayListC = ha5Var2.c();
                                    boolean z22 = z2;
                                    long j22 = j2;
                                    if (z22) {
                                        if (arrayListC.indexOf(Long.valueOf(j22)) == -1) {
                                            arrayListC.add(0, Long.valueOf(j22));
                                            ha5Var2.a(arrayListC);
                                        }
                                    } else if (arrayListC.remove(Long.valueOf(j22))) {
                                        ha5Var2.a(arrayListC);
                                    }
                                    aecVar.r();
                                    return;
                                } finally {
                                    aecVar.l();
                                }
                            default:
                                y95 y95Var2 = (y95) y95Var;
                                aec aecVar2 = y95Var2.a;
                                aecVar2.c();
                                try {
                                    ArrayList arrayListC2 = y95Var2.c();
                                    boolean z3 = z2;
                                    long j3 = j2;
                                    if (z3) {
                                        if (arrayListC2.indexOf(Long.valueOf(j3)) == -1) {
                                            arrayListC2.add(0, Long.valueOf(j3));
                                            y95Var2.a(arrayListC2);
                                        }
                                    } else if (arrayListC2.remove(Long.valueOf(j3))) {
                                        y95Var2.a(arrayListC2);
                                    }
                                    aecVar2.r();
                                    return;
                                } finally {
                                    aecVar2.l();
                                }
                        }
                    }
                });
        }
    }
}
