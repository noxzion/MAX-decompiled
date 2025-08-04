package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* loaded from: classes.dex */
public final class z20 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ a30 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z20(a30 a30Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = a30Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        a30 a30Var = this.c;
        a30Var.g(w20.b((Context) a30Var.b, (k20) a30Var.y0, (i30) a30Var.x0));
    }
}
