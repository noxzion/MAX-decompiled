package defpackage;

import one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener;

/* loaded from: classes.dex */
public final class c0a implements SystemServicesManager$PushTokenGeneratedListener {
    public final /* synthetic */ e0a a;

    public c0a(e0a e0aVar) {
        this.a = e0aVar;
    }

    @Override // one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener
    public final void onPushTokenGenerated(String str) {
        e0a e0aVar = this.a;
        e0aVar.i.m(null, e0aVar.e());
    }
}
