package defpackage;

import android.view.View;
import one.me.chatscreen.mediabar.permission.MediaBarPermissionWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class iz7 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaBarPermissionWidget b;

    public /* synthetic */ iz7(MediaBarPermissionWidget mediaBarPermissionWidget, int i) {
        this.a = i;
        this.b = mediaBarPermissionWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaBarPermissionWidget mediaBarPermissionWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MediaBarPermissionWidget.Z;
                mediaBarPermissionWidget.l0();
                break;
            case 1:
                k77[] k77VarArr2 = MediaBarPermissionWidget.Z;
                mediaBarPermissionWidget.l0();
                break;
            default:
                k77[] k77VarArr3 = MediaBarPermissionWidget.Z;
                mediaBarPermissionWidget.l0();
                break;
        }
    }
}
