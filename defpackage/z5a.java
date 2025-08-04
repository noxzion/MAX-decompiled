package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import one.me.android.deeplink.NewWidgetActivity;

/* loaded from: classes.dex */
public final class z5a {
    public final Context a;
    public final t97 b;

    public z5a(Context context, t97 t97Var) {
        this.a = context;
        this.b = t97Var;
    }

    public final void a(long j) {
        Uri uriD = am7.d(us8.j(j, ":chats?id=", "&type=local"), ((gg7) ((al) this.b.getValue())).b, null);
        int i = NewWidgetActivity.Z0;
        Context context = this.a;
        Intent intent = new Intent(context, (Class<?>) NewWidgetActivity.class);
        intent.putExtra("deep_link", uriD);
        intent.putExtra("snackbar", (Parcelable) null);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }
}
