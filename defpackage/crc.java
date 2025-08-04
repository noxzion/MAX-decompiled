package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.search.SearchMessageBottomWidget;

/* loaded from: classes.dex */
public final class crc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ View Y;
    public final /* synthetic */ SearchMessageBottomWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crc(View view, SearchMessageBottomWidget searchMessageBottomWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = view;
        this.Z = searchMessageBottomWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        crc crcVar = (crc) n((yrc) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        crcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        crc crcVar = new crc(this.Y, this.Z, continuation);
        crcVar.X = obj;
        return crcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        yrc yrcVar = (yrc) this.X;
        boolean z = yrcVar instanceof urc;
        this.Y.setVisibility(z ? 0 : 8);
        if (!(yrcVar instanceof vrc) && !(yrcVar instanceof wrc)) {
            if (!z) {
                throw new NoWhenBranchMatchedException();
            }
            urc urcVar = (urc) yrcVar;
            k77[] k77VarArr = SearchMessageBottomWidget.w0;
            SearchMessageBottomWidget searchMessageBottomWidget = this.Z;
            AppCompatTextView appCompatTextViewM0 = searchMessageBottomWidget.m0();
            Context context = searchMessageBottomWidget.getContext();
            int i = urcVar.a;
            appCompatTextViewM0.setText(i == 0 ? context.getString(k2a.g) : context.getString(k2a.h, Integer.valueOf(urcVar.b), Integer.valueOf(i)));
            boolean z2 = urcVar.c;
            searchMessageBottomWidget.Y = z2;
            searchMessageBottomWidget.q0(searchMessageBottomWidget.o0(), z2);
            boolean z3 = urcVar.d;
            searchMessageBottomWidget.Z = z3;
            searchMessageBottomWidget.q0(searchMessageBottomWidget.l0(), z3);
        }
        return jue.a;
    }
}
