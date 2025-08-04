package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.permission.MediaBarPermissionWidget;

/* loaded from: classes.dex */
public final class jz7 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ MediaBarPermissionWidget Y;
    public final /* synthetic */ FrameLayout Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz7(MediaBarPermissionWidget mediaBarPermissionWidget, FrameLayout frameLayout, Continuation continuation) {
        super(2, continuation);
        this.Y = mediaBarPermissionWidget;
        this.Z = frameLayout;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        jz7 jz7Var = (jz7) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        jz7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jz7 jz7Var = new jz7(this.Y, this.Z, continuation);
        jz7Var.X = ((Boolean) obj).booleanValue();
        return jz7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        View rootView;
        wx3.H(obj);
        boolean z = this.X;
        MediaBarPermissionWidget mediaBarPermissionWidget = this.Y;
        if (z) {
            rootView = ((os1) mediaBarPermissionWidget.o.getValue()).getRootView();
            a24.Z(rootView, 300L, new iz7(mediaBarPermissionWidget, 2));
        } else {
            k77[] k77VarArr = MediaBarPermissionWidget.Z;
            mediaBarPermissionWidget.getClass();
            k77 k77Var = MediaBarPermissionWidget.Z[0];
            rootView = (LinearLayout) mediaBarPermissionWidget.c.getValue();
        }
        FrameLayout frameLayout = this.Z;
        frameLayout.removeAllViews();
        frameLayout.addView(rootView);
        return jue.a;
    }
}
