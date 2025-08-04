package defpackage;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class c18 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ LinearLayout Y;
    public final /* synthetic */ MediaBarWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c18(Continuation continuation, LinearLayout linearLayout, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = linearLayout;
        this.Z = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        c18 c18Var = (c18) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        c18Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        c18 c18Var = new c18(continuation, this.Y, this.Z);
        c18Var.X = obj;
        return c18Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        uwc uwcVar;
        wx3.H(obj);
        int i = ((Boolean) this.X).booleanValue() ? 0 : 8;
        LinearLayout linearLayout = this.Y;
        linearLayout.setVisibility(i);
        k77[] k77VarArr = MediaBarWidget.h1;
        MediaBarWidget mediaBarWidget = this.Z;
        mediaBarWidget.getClass();
        k77[] k77VarArr2 = MediaBarWidget.h1;
        k77 k77Var = k77VarArr2[12];
        RecyclerView recyclerView = (RecyclerView) mediaBarWidget.M0.getValue();
        if (linearLayout.getVisibility() == 0) {
            k77 k77Var2 = k77VarArr2[11];
            uwcVar = (uwc) mediaBarWidget.L0.getValue();
        } else {
            uwcVar = null;
        }
        recyclerView.setAdapter(uwcVar);
        return jue.a;
    }
}
