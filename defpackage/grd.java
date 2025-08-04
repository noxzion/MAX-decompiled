package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.Concurrent_commonKt;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class grd extends p3 implements mc9, cw1, g36 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(grd.class, Object.class, "_state$volatile");
    public int X;
    private volatile /* synthetic */ Object _state$volatile;

    public grd(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.lc9, defpackage.rj5
    public final Object a(Object obj, Continuation continuation) {
        setValue(obj);
        return jue.a;
    }

    @Override // defpackage.mc9
    public final boolean b(Object obj, Object obj2) {
        if (obj == null) {
            obj = wr9.a;
        }
        if (obj2 == null) {
            obj2 = wr9.a;
        }
        return m(obj, obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0079, code lost:
    
        if (r12 != r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x008f, B:41:0x0095], limit reached: 70 */
    /* JADX WARN: Path cross not found for [B:41:0x0095, B:39:0x008f], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0079, B:33:0x0081, B:36:0x0088, B:37:0x008c, B:39:0x008f, B:49:0x00b0, B:52:0x00bd, B:53:0x00d7, B:59:0x00e9, B:56:0x00e0, B:58:0x00e6, B:41:0x0095, B:45:0x009c, B:21:0x004d), top: B:66:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0079, B:33:0x0081, B:36:0x0088, B:37:0x008c, B:39:0x008f, B:49:0x00b0, B:52:0x00bd, B:53:0x00d7, B:59:0x00e9, B:56:0x00e0, B:58:0x00e6, B:41:0x0095, B:45:0x009c, B:21:0x004d), top: B:66:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x0079, B:33:0x0081, B:36:0x0088, B:37:0x008c, B:39:0x008f, B:49:0x00b0, B:52:0x00bd, B:53:0x00d7, B:59:0x00e9, B:56:0x00e0, B:58:0x00e6, B:41:0x0095, B:45:0x009c, B:21:0x004d), top: B:66:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [ird] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [q3] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ird] */
    /* JADX WARN: Type inference failed for: r2v7, types: [ird] */
    /* JADX WARN: Type inference failed for: r2v8, types: [ird] */
    /* JADX WARN: Type inference failed for: r8v1, types: [p3] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [grd] */
    /* JADX WARN: Type inference failed for: r8v5, types: [grd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [grd] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00bc -> B:31:0x0079). Please report as a decompilation issue!!! */
    @Override // defpackage.pj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.rj5 r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.grd.c(rj5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.g36
    public final pj5 d(hu3 hu3Var, int i, int i2) {
        Symbol symbol = hrd.a;
        return (((i < 0 || i >= 2) && i != -2) || i2 != 2) ? icd.e(this, hu3Var, i, i2) : this;
    }

    @Override // defpackage.lc9
    public final void f() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.lc9
    public final boolean g(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // defpackage.mc9, defpackage.zqd
    public final Object getValue() {
        Symbol symbol = wr9.a;
        Object obj = Y.get(this);
        if (obj == symbol) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.p3
    public final q3 h() {
        return new ird();
    }

    @Override // defpackage.p3
    public final q3[] j() {
        return new ird[2];
    }

    public final List l() {
        return Collections.singletonList(getValue());
    }

    public final boolean m(Object obj, Object obj2) {
        int i;
        q3[] q3VarArr;
        Symbol symbol;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !hhd.f(obj3, obj)) {
                return false;
            }
            if (hhd.f(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.X;
            if ((i2 & 1) != 0) {
                this.X = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.X = i3;
            q3[] q3VarArr2 = this.a;
            while (true) {
                ird[] irdVarArr = (ird[]) q3VarArr2;
                if (irdVarArr != null) {
                    for (ird irdVar : irdVarArr) {
                        if (irdVar != null) {
                            AtomicReference atomicReference = irdVar.a;
                            while (true) {
                                Object value = Concurrent_commonKt.getValue(atomicReference);
                                if (value != null && value != (symbol = hrd.b)) {
                                    Symbol symbol2 = hrd.a;
                                    if (value != symbol2) {
                                        while (!atomicReference.compareAndSet(value, symbol2)) {
                                            if (atomicReference.get() != value) {
                                                break;
                                            }
                                        }
                                        ((zv1) value).resumeWith(jue.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(value, symbol)) {
                                        if (atomicReference.get() != value) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.X;
                    if (i == i3) {
                        this.X = i3 + 1;
                        return true;
                    }
                    q3VarArr = this.a;
                }
                q3VarArr2 = q3VarArr;
                i3 = i;
            }
        }
    }

    @Override // defpackage.mc9
    public final void setValue(Object obj) {
        if (obj == null) {
            obj = wr9.a;
        }
        m(null, obj);
    }
}
