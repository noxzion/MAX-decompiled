package defpackage;

import android.content.Context;
import android.graphics.PointF;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;

/* loaded from: classes.dex */
public final class m81 implements l81, qk1 {
    public final t97 a;
    public final PointF b;
    public final t97 c;

    public m81(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.c = ez3.O(3, new xq(3, t97Var));
        ((vp1) t97Var2.getValue()).d(this);
        this.b = kjd.y((Context) t97Var.getValue());
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) {
        super.onDestroyed(conversationDestroyedInfo);
        PointF pointFY = kjd.y((Context) this.a.getValue());
        PointF pointF = this.b;
        pointF.x = pointFY.x;
        pointF.y = pointFY.y;
    }
}
