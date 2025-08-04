package defpackage;

import android.widget.TextView;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class b5c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordExitBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5c(Continuation continuation, RecordExitBottomSheet recordExitBottomSheet) {
        super(2, continuation);
        this.Y = recordExitBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        b5c b5cVar = (b5c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        b5cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b5c b5cVar = new b5c(continuation, this.Y);
        b5cVar.X = obj;
        return b5cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        e5c e5cVar = (e5c) this.X;
        k77[] k77VarArr = RecordExitBottomSheet.K0;
        RecordExitBottomSheet recordExitBottomSheet = this.Y;
        recordExitBottomSheet.E0().setText(e5cVar.a.a(recordExitBottomSheet.getContext()));
        TextView textViewD0 = recordExitBottomSheet.D0();
        mge mgeVar = e5cVar.b;
        textViewD0.setText(mgeVar != null ? mgeVar.a(recordExitBottomSheet.getContext()) : null);
        recordExitBottomSheet.D0().setVisibility(mgeVar != null ? 0 : 8);
        CharSequence charSequenceA = e5cVar.e.a(recordExitBottomSheet.getContext());
        recordExitBottomSheet.C0().setTitle(charSequenceA);
        recordExitBottomSheet.C0().setVisibility((charSequenceA == null || charSequenceA.length() == 0) ^ true ? 0 : 8);
        recordExitBottomSheet.z0().setVisibility(e5cVar.f ? 0 : 8);
        OneMeButton oneMeButtonA0 = recordExitBottomSheet.A0();
        d5c d5cVar = e5cVar.c;
        oneMeButtonA0.setMode(d5cVar.c);
        oneMeButtonA0.setText(d5cVar.b.a(oneMeButtonA0.getContext()));
        a24.Z(oneMeButtonA0, 300L, new fq(recordExitBottomSheet, 4, e5cVar));
        OneMeButton oneMeButtonB0 = recordExitBottomSheet.B0();
        d5c d5cVar2 = e5cVar.d;
        oneMeButtonB0.setMode(d5cVar2.c);
        oneMeButtonB0.setText(d5cVar2.b.a(oneMeButtonB0.getContext()));
        a24.Z(oneMeButtonB0, 300L, new jsc(12, recordExitBottomSheet));
        return jue.a;
    }
}
