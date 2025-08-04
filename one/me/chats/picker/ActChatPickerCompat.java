package one.me.chats.picker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import defpackage.az1;
import defpackage.bm3;
import defpackage.im;
import defpackage.km4;
import defpackage.lr4;
import defpackage.n06;
import defpackage.nt3;
import defpackage.pae;
import defpackage.sgc;
import defpackage.t5;
import defpackage.t97;
import defpackage.tp2;
import defpackage.u5;
import defpackage.x87;
import kotlin.Metadata;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/chats/picker/ActChatPickerCompat;", "Lim;", "<init>", "()V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class ActChatPickerCompat extends im {
    public static final int P0 = View.generateViewId();
    public final t97 O0 = tp2.a.getAccessor().d(pae.class);

    @Override // androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        lr4.a(this);
        getWindow().clearFlags(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
        t5 t5Var = new t5(this);
        az1 az1VarB = x87.b(t5Var.getContext());
        int i = P0;
        az1VarB.setId(i);
        nt3 nt3Var = new nt3(-1, -1);
        nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
        t5Var.addView(az1VarB, nt3Var);
        t5Var.onThemeChanged(km4.y0.n(this).g());
        setContentView(t5Var);
        super.onCreate(bundle);
        sgc sgcVarC = bm3.c(this, (ViewGroup) findViewById(i), bundle);
        sgcVarC.Q(true);
        sgcVarC.e = 3;
        if (!sgcVarC.n()) {
            Intent intent = getIntent();
            if (intent == null || (bundle2 = intent.getExtras()) == null) {
                bundle2 = new Bundle();
            }
            sgcVarC.R(n06.f(new PickerChatController(bundle2), null, null));
        }
        sgcVarC.a(new u5(0, this));
    }
}
