package one.me.android.logout;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.a9a;
import defpackage.n1g;
import defpackage.s8a;
import defpackage.v8a;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/android/logout/LogoutScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "oneme_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class LogoutScreen extends Widget {
    public final boolean a;

    public LogoutScreen() {
        super(null, 0, 3, null);
        this.a = true;
    }

    @Override // defpackage.rr3
    public final boolean handleBack() {
        return true;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: isDialog, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setBackgroundColor(n1g.c0(-7829368, 0.5f));
        a9a a9aVar = new a9a(frameLayout.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        a9aVar.setLayoutParams(layoutParams);
        a9aVar.setAppearance(s8a.a);
        a9aVar.setSize(v8a.a);
        frameLayout.addView(a9aVar);
        return frameLayout;
    }
}
