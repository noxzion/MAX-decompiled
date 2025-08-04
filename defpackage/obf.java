package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class obf implements o6c {
    @Override // defpackage.o6c
    public final void b(View view) {
    }

    @Override // defpackage.o6c
    public final void d(View view) {
        n6c n6cVar = (n6c) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) n6cVar).width != -1 || ((ViewGroup.MarginLayoutParams) n6cVar).height != -1) {
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }
}
