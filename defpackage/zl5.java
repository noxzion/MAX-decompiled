package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import one.me.sdk.transfer.exceptions.HttpUrlExpiredException;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.rx.TamTamObservables$TamObservableException;

/* loaded from: classes.dex */
public final class zl5 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public int Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object w0;
    public final /* synthetic */ Object x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl5(Object obj, Object obj2, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.w0 = obj;
        this.x0 = obj2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.X) {
            case 0:
                zl5 zl5Var = new zl5((i26) this.x0, (Continuation) obj3, 0);
                zl5Var.Z = (rj5) obj;
                zl5Var.w0 = obj2;
                break;
            case 1:
                zl5 zl5Var2 = new zl5((Continuation) obj3, (m26) this.x0, 1);
                zl5Var2.Z = (rj5) obj;
                zl5Var2.w0 = (Object[]) obj2;
                break;
            case 2:
                zl5 zl5Var3 = new zl5((Continuation) obj3, (o26) this.x0, 2);
                zl5Var3.Z = (rj5) obj;
                zl5Var3.w0 = (Object[]) obj2;
                break;
            case 3:
                zl5 zl5Var4 = new zl5((Continuation) obj3, (p26) this.x0, 3);
                zl5Var4.Z = (rj5) obj;
                zl5Var4.w0 = (Object[]) obj2;
                break;
            case 4:
                zl5 zl5Var5 = new zl5((k26) this.x0, (Continuation) obj3, 4);
                zl5Var5.Z = (rj5) obj;
                zl5Var5.w0 = (Object[]) obj2;
                break;
            case 5:
                zl5 zl5Var6 = new zl5((ef7) this.x0, (Continuation) obj3, 5);
                zl5Var6.Z = (rj5) obj;
                zl5Var6.w0 = (Throwable) obj2;
                break;
            case 6:
                zl5 zl5Var7 = new zl5((uj8) this.x0, (Continuation) obj3, 6);
                zl5Var7.Z = (List) obj;
                zl5Var7.w0 = (si8) obj2;
                break;
            case 7:
                zl5 zl5Var8 = new zl5((Continuation) obj3, (uj8) this.x0, 7);
                zl5Var8.Z = (rj5) obj;
                zl5Var8.w0 = obj2;
                break;
            case 8:
                zl5 zl5Var9 = new zl5((Continuation) obj3, (fkd) this.x0, 8);
                zl5Var9.Z = (rj5) obj;
                zl5Var9.w0 = obj2;
                break;
            case 9:
                zl5 zl5Var10 = new zl5((h6e) this.w0, (fwe) this.x0, (Continuation) obj3, 9);
                zl5Var10.Z = (Throwable) obj2;
                zl5Var10.o(jue.a);
                break;
            case 10:
                zl5 zl5Var11 = new zl5((h6e) this.w0, (wve) this.x0, (Continuation) obj3, 10);
                zl5Var11.Z = (Throwable) obj2;
                zl5Var11.o(jue.a);
                break;
            default:
                zl5 zl5Var12 = new zl5((n6e) this.w0, (ys8) this.x0, (Continuation) obj3, 11);
                zl5Var12.Z = (Throwable) obj2;
                zl5Var12.o(jue.a);
                break;
        }
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        rj5 rj5Var;
        rj5 rj5Var2;
        rj5 rj5Var3;
        rj5 rj5Var4;
        rj5 rj5Var5;
        Throwable th;
        switch (this.X) {
            case 0:
                pu3 pu3Var = pu3.a;
                int i = this.Y;
                if (i == 0) {
                    wx3.H(obj);
                    rj5Var = (rj5) this.Z;
                    Object obj2 = this.w0;
                    this.Z = rj5Var;
                    this.Y = 1;
                    obj = ((i26) this.x0).invoke(obj2, this);
                    if (obj == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wx3.H(obj);
                        return jue.a;
                    }
                    rj5Var = (rj5) this.Z;
                    wx3.H(obj);
                }
                this.Z = null;
                this.Y = 2;
                if (rj5Var.a(obj, this) == pu3Var) {
                    return pu3Var;
                }
                return jue.a;
            case 1:
                pu3 pu3Var2 = pu3.a;
                int i2 = this.Y;
                if (i2 == 0) {
                    wx3.H(obj);
                    rj5Var2 = (rj5) this.Z;
                    Object[] objArr = (Object[]) this.w0;
                    Object obj3 = objArr[0];
                    Object obj4 = objArr[1];
                    Object obj5 = objArr[2];
                    this.Z = rj5Var2;
                    this.Y = 1;
                    obj = ((m26) this.x0).h(obj3, obj4, obj5, this);
                    if (obj == pu3Var2) {
                        return pu3Var2;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wx3.H(obj);
                        return jue.a;
                    }
                    rj5Var2 = (rj5) this.Z;
                    wx3.H(obj);
                }
                this.Z = null;
                this.Y = 2;
                if (rj5Var2.a(obj, this) == pu3Var2) {
                    return pu3Var2;
                }
                return jue.a;
            case 2:
                pu3 pu3Var3 = pu3.a;
                int i3 = this.Y;
                if (i3 == 0) {
                    wx3.H(obj);
                    rj5Var3 = (rj5) this.Z;
                    Object[] objArr2 = (Object[]) this.w0;
                    Object obj6 = objArr2[0];
                    Object obj7 = objArr2[1];
                    Object obj8 = objArr2[2];
                    Object obj9 = objArr2[3];
                    this.Z = rj5Var3;
                    this.Y = 1;
                    obj = ((o26) this.x0).m(obj6, obj7, obj8, obj9, this);
                    if (obj == pu3Var3) {
                        return pu3Var3;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wx3.H(obj);
                        return jue.a;
                    }
                    rj5Var3 = (rj5) this.Z;
                    wx3.H(obj);
                }
                this.Z = null;
                this.Y = 2;
                if (rj5Var3.a(obj, this) == pu3Var3) {
                    return pu3Var3;
                }
                return jue.a;
            case 3:
                pu3 pu3Var4 = pu3.a;
                int i4 = this.Y;
                jue jueVar = jue.a;
                if (i4 == 0) {
                    wx3.H(obj);
                    rj5Var4 = (rj5) this.Z;
                    Object[] objArr3 = (Object[]) this.w0;
                    Object obj10 = objArr3[0];
                    Object obj11 = objArr3[1];
                    Object obj12 = objArr3[2];
                    Object obj13 = objArr3[3];
                    Object obj14 = objArr3[4];
                    this.Z = rj5Var4;
                    this.Y = 1;
                    ((p26) this.x0).k(obj10, obj11, obj12, obj13, obj14, this);
                    if (jueVar == pu3Var4) {
                        return pu3Var4;
                    }
                    obj = jueVar;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wx3.H(obj);
                        return jueVar;
                    }
                    rj5Var4 = (rj5) this.Z;
                    wx3.H(obj);
                }
                this.Z = null;
                this.Y = 2;
                if (rj5Var4.a(obj, this) == pu3Var4) {
                    return pu3Var4;
                }
                return jueVar;
            case 4:
                pu3 pu3Var5 = pu3.a;
                int i5 = this.Y;
                if (i5 == 0) {
                    wx3.H(obj);
                    rj5Var5 = (rj5) this.Z;
                    Object[] objArr4 = (Object[]) this.w0;
                    Object obj15 = objArr4[0];
                    Object obj16 = objArr4[1];
                    this.Z = rj5Var5;
                    this.Y = 1;
                    obj = ((k26) this.x0).invoke(obj15, obj16, this);
                    if (obj == pu3Var5) {
                        return pu3Var5;
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wx3.H(obj);
                        return jue.a;
                    }
                    rj5Var5 = (rj5) this.Z;
                    wx3.H(obj);
                }
                this.Z = null;
                this.Y = 2;
                if (rj5Var5.a(obj, this) == pu3Var5) {
                    return pu3Var5;
                }
                return jue.a;
            case 5:
                pu3 pu3Var6 = pu3.a;
                int i6 = this.Y;
                if (i6 == 0) {
                    wx3.H(obj);
                    rj5 rj5Var6 = (rj5) this.Z;
                    Throwable th2 = (Throwable) this.w0;
                    if (!(th2 instanceof CancellationException)) {
                        udd.s(((ef7) this.x0).r, "fail", th2);
                        xd7 xd7Var = xd7.a;
                        this.Z = null;
                        this.Y = 1;
                        if (rj5Var6.a(xd7Var, this) == pu3Var6) {
                            return pu3Var6;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            case 6:
                pu3 pu3Var7 = pu3.a;
                int i7 = this.Y;
                if (i7 == 0) {
                    wx3.H(obj);
                    List list = (List) this.Z;
                    si8 si8Var = (si8) this.w0;
                    this.Z = null;
                    this.Y = 1;
                    obj = uj8.q(si8Var, (uj8) this.x0, list, this);
                    if (obj == pu3Var7) {
                        return pu3Var7;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return o23.s0((Iterable) obj);
            case 7:
                pu3 pu3Var8 = pu3.a;
                int i8 = this.Y;
                if (i8 == 0) {
                    wx3.H(obj);
                    rj5 rj5Var7 = (rj5) this.Z;
                    List list2 = (List) this.w0;
                    uj8 uj8Var = (uj8) this.x0;
                    pj5 pj5VarX = ez3.x(new ck5(new v11(list2, new s0c(uj8Var.Y.a), new zl5(uj8Var, (Continuation) null, 6)), new pj8(list2, null)), 200L);
                    this.Y = 1;
                    if (ez3.C(pj5VarX, rj5Var7, this) == pu3Var8) {
                        return pu3Var8;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            case 8:
                pu3 pu3Var9 = pu3.a;
                int i9 = this.Y;
                if (i9 == 0) {
                    wx3.H(obj);
                    rj5 rj5Var8 = (rj5) this.Z;
                    ((Number) this.w0).intValue();
                    fkd fkdVar = (fkd) this.x0;
                    pj5 pj5VarJ = ez3.J(ez3.z(new v11(new ik5(((aw2) ((bv2) fkdVar.e.getValue())).m(fkdVar.a), 2), new ik5(((ap3) fkdVar.f.getValue()).c(fkdVar.d), 2), new f5c(fkdVar, (Continuation) null, 4), 4)), ((n3a) fkdVar.c).b());
                    this.Y = 1;
                    if (ez3.C(pj5VarJ, rj5Var8, this) == pu3Var9) {
                        return pu3Var9;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            case 9:
                pu3 pu3Var10 = pu3.a;
                int i10 = this.Y;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th3 = (Throwable) this.Z;
                    wx3.H(obj);
                    throw th3;
                }
                wx3.H(obj);
                Throwable th4 = (Throwable) this.Z;
                h6e h6eVar = (h6e) this.w0;
                udd.s(h6eVar.b, "Got error during upload", th4);
                h6eVar.a.e(th4);
                this.Z = th4;
                this.Y = 1;
                if (h6eVar.h((fwe) this.x0, this) == pu3Var10) {
                    return pu3Var10;
                }
                throw th4;
            case 10:
                pu3 pu3Var11 = pu3.a;
                int i11 = this.Y;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th5 = (Throwable) this.Z;
                    wx3.H(obj);
                    throw th5;
                }
                wx3.H(obj);
                Throwable th6 = (Throwable) this.Z;
                boolean z = th6 instanceof HttpUrlExpiredException;
                wve wveVar = (wve) this.x0;
                h6e h6eVar2 = (h6e) this.w0;
                if (!z) {
                    ((i03) ((f03) h6eVar2.d.getValue())).getClass();
                    TimeUnit timeUnit = TimeUnit.DAYS;
                    if (timeUnit.toMillis(7L) <= 0) {
                        throw th6;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - wveVar.i;
                    ((i03) ((f03) h6eVar2.d.getValue())).getClass();
                    if (jCurrentTimeMillis > timeUnit.toMillis(7L)) {
                        throw new TamTamObservables$TamObservableException("timeout reached", th6);
                    }
                    throw th6;
                }
                this.Z = th6;
                this.Y = 1;
                udd.T(h6eVar2.b, "Url is expired, reset it in repository", new Object[0]);
                vve vveVarB = wveVar.b();
                vveVarB.d = null;
                vveVarB.e = 0.0f;
                Object objF = h6eVar2.f(new wve(vveVarB), this);
                if (objF != pu3Var11) {
                    objF = jue.a;
                }
                if (objF == pu3Var11) {
                    return pu3Var11;
                }
                throw th6;
            default:
                pu3 pu3Var12 = pu3.a;
                int i12 = this.Y;
                if (i12 == 0) {
                    wx3.H(obj);
                    Throwable th7 = (Throwable) this.Z;
                    n6e n6eVar = (n6e) this.w0;
                    n6eVar.getClass();
                    if (!(th7 instanceof TamErrorException) || !"invalid.token".equals(((TamErrorException) th7).a.b)) {
                        throw th7;
                    }
                    fwe fweVarA = n6e.a(n6eVar, (ys8) this.x0);
                    h6e h6eVar3 = (h6e) n6eVar.b.getValue();
                    this.Z = th7;
                    this.Y = 1;
                    if (h6eVar3.d(fweVarA, this) == pu3Var12) {
                        return pu3Var12;
                    }
                    th = th7;
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) this.Z;
                    wx3.H(obj);
                }
                throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl5(Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.x0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl5(Continuation continuation, Object obj, int i) {
        super(3, continuation);
        this.X = i;
        this.x0 = obj;
    }
}
