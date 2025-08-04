package ru.ok.android.externcalls.sdk.util;

import defpackage.bm1;
import defpackage.cnc;
import defpackage.de;
import defpackage.ihd;
import defpackage.mv9;
import defpackage.nhd;
import defpackage.of3;
import defpackage.pf3;
import defpackage.pn1;
import defpackage.s16;
import defpackage.xi4;
import defpackage.yhd;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "T", "Lkotlin/Function0;", "Lpf3;", "onSuccess", "Ljava/lang/Runnable;", "onError", "Lxi4;", "executeOnIoThread", "(Ls16;Lpf3;Ljava/lang/Runnable;)Lxi4;", "calls-sdk_release"}, k = 2, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class CallsThreadUtilsKt {
    public static final <T> xi4 executeOnIoThread(s16 s16Var, final pf3 pf3Var, final Runnable runnable) {
        yhd yhdVarI = new mv9(1, new bm1(2, s16Var)).m(cnc.b()).i(de.a());
        pn1 pn1Var = new pn1(new of3() { // from class: ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt.executeOnIoThread.2
            @Override // defpackage.of3
            public final void accept(T t) {
                pf3Var.accept(t);
            }
        }, 2, new of3() { // from class: ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt.executeOnIoThread.3
            @Override // defpackage.of3
            public final void accept(Throwable th) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        yhdVarI.k(pn1Var);
        return pn1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeOnIoThread$lambda$0(s16 s16Var, nhd nhdVar) {
        try {
            ((ihd) nhdVar).a(s16Var.invoke());
        } catch (Throwable th) {
            ((ihd) nhdVar).onError(th);
        }
    }
}
