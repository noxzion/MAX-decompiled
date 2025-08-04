package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;

/* loaded from: classes2.dex */
public final class g3e extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SuggestionsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3e(SuggestionsWidget suggestionsWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = suggestionsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        g3e g3eVar = (g3e) n((q2e) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g3eVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g3e g3eVar = new g3e(this.Y, continuation);
        g3eVar.X = obj;
        return g3eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        q2e q2eVar = (q2e) this.X;
        SuggestionsWidget suggestionsWidget = this.Y;
        if (q2eVar == null) {
            k77[] k77VarArr = SuggestionsWidget.F0;
            suggestionsWidget.B0();
        } else {
            List list = q2eVar.b;
            boolean zIsEmpty = list.isEmpty();
            boolean z = !zIsEmpty;
            k77[] k77VarArr2 = SuggestionsWidget.F0;
            suggestionsWidget.y0().setVisibility(zIsEmpty ? 0 : 8);
            suggestionsWidget.z0().setVisibility(z ? 0 : 8);
            suggestionsWidget.y0().setText(q2eVar.a == p2e.c ? z9a.p : z9a.q);
            ((v2e) suggestionsWidget.y0.getValue()).E(list);
        }
        return jue.a;
    }
}
