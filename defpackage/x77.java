package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.Continuation;
import one.me.keyboardmedia.emoji.KeyboardEmojiWidget;

/* loaded from: classes.dex */
public final class x77 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ KeyboardEmojiWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x77(KeyboardEmojiWidget keyboardEmojiWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = keyboardEmojiWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x77 x77Var = (x77) n((sv4) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x77Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x77 x77Var = new x77(this.Y, continuation);
        x77Var.X = obj;
        return x77Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sv4 sv4Var = (sv4) this.X;
        k77[] k77VarArr = KeyboardEmojiWidget.w0;
        KeyboardEmojiWidget keyboardEmojiWidget = this.Y;
        RecyclerView recyclerViewL0 = keyboardEmojiWidget.l0();
        int i = sv4Var.b;
        if (i >= 0) {
            recyclerViewL0.E0();
            GridLayoutManager gridLayoutManagerP = gp0.p(recyclerViewL0);
            if (gridLayoutManagerP != null) {
                gridLayoutManagerP.n1(i, 0);
            }
        }
        RecyclerView recyclerViewM0 = keyboardEmojiWidget.m0();
        int i2 = sv4Var.c;
        if (i2 >= 0) {
            recyclerViewM0.E0();
            recyclerViewM0.x0(i2);
        }
        if (sv4Var.b >= 0) {
            keyboardEmojiWidget.l0().Y();
        }
        return jue.a;
    }
}
