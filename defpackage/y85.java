package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class y85 implements j26, zt {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;

    public /* synthetic */ y85(int i, int i2, long j) {
        this.a = i2;
        this.b = j;
        this.c = i;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                final ha5 ha5Var = (ha5) obj;
                final long j = this.b;
                final int i = this.c;
                final int i2 = 0;
                return new y63(1, new j6() { // from class: z85
                    @Override // defpackage.j6
                    public final void run() {
                        int i3;
                        int i4;
                        switch (i2) {
                            case 0:
                                long j2 = j;
                                ha5 ha5Var2 = (ha5) ha5Var;
                                aec aecVar = ha5Var2.a;
                                aecVar.c();
                                try {
                                    ArrayList arrayListC = ha5Var2.c();
                                    int iIndexOf = arrayListC.indexOf(Long.valueOf(j2));
                                    if (iIndexOf >= 0 && (i3 = i) >= 0 && i3 < arrayListC.size()) {
                                        Object obj2 = arrayListC.get(iIndexOf);
                                        arrayListC.remove(iIndexOf);
                                        arrayListC.add(i3, obj2);
                                        ha5Var2.a(arrayListC);
                                    }
                                    aecVar.r();
                                    return;
                                } finally {
                                    aecVar.l();
                                }
                            default:
                                long j3 = j;
                                y95 y95Var = (y95) ha5Var;
                                aec aecVar2 = y95Var.a;
                                aecVar2.c();
                                try {
                                    ArrayList arrayListC2 = y95Var.c();
                                    int iIndexOf2 = arrayListC2.indexOf(Long.valueOf(j3));
                                    if (iIndexOf2 >= 0 && (i4 = i) >= 0 && i4 < arrayListC2.size()) {
                                        Object obj3 = arrayListC2.get(iIndexOf2);
                                        arrayListC2.remove(iIndexOf2);
                                        arrayListC2.add(i4, obj3);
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
                return new w63(((p95) obj).a(), 2, new y85(this.c, 2, this.b));
            default:
                final y95 y95Var = (y95) obj;
                final long j2 = this.b;
                final int i3 = this.c;
                final int i4 = 1;
                return new y63(1, new j6() { // from class: z85
                    @Override // defpackage.j6
                    public final void run() {
                        int i32;
                        int i42;
                        switch (i4) {
                            case 0:
                                long j22 = j2;
                                ha5 ha5Var2 = (ha5) y95Var;
                                aec aecVar = ha5Var2.a;
                                aecVar.c();
                                try {
                                    ArrayList arrayListC = ha5Var2.c();
                                    int iIndexOf = arrayListC.indexOf(Long.valueOf(j22));
                                    if (iIndexOf >= 0 && (i32 = i3) >= 0 && i32 < arrayListC.size()) {
                                        Object obj2 = arrayListC.get(iIndexOf);
                                        arrayListC.remove(iIndexOf);
                                        arrayListC.add(i32, obj2);
                                        ha5Var2.a(arrayListC);
                                    }
                                    aecVar.r();
                                    return;
                                } finally {
                                    aecVar.l();
                                }
                            default:
                                long j3 = j2;
                                y95 y95Var2 = (y95) y95Var;
                                aec aecVar2 = y95Var2.a;
                                aecVar2.c();
                                try {
                                    ArrayList arrayListC2 = y95Var2.c();
                                    int iIndexOf2 = arrayListC2.indexOf(Long.valueOf(j3));
                                    if (iIndexOf2 >= 0 && (i42 = i3) >= 0 && i42 < arrayListC2.size()) {
                                        Object obj3 = arrayListC2.get(iIndexOf2);
                                        arrayListC2.remove(iIndexOf2);
                                        arrayListC2.add(i42, obj3);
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

    public /* synthetic */ y85(int i, long j) {
        this.a = 3;
        this.c = i;
        this.b = j;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public ch7 mo45apply(Object obj) {
        return swb.A(new jc8(this.c, this.b, (List) obj));
    }
}
