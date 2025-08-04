package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zr5 implements tr5 {
    public final List a;
    public final int b = xob.oneme_folder_widget_section_view_type;
    public final long c = xob.oneme_folder_widget_section_id;

    public zr5(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.c;
    }

    @Override // defpackage.pg7
    public final int l() {
        return this.b;
    }
}
