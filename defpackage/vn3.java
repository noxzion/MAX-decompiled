package defpackage;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class vn3 extends b7c {
    public final sn3 J0;
    public final gg0 K0;

    public vn3(Context context, sn3 sn3Var) {
        gg0 gg0Var = (gg0) zf0.a.getAccessor().c(gg0.class);
        p4a p4aVar = new p4a(context, null);
        super(p4aVar);
        this.J0 = sn3Var;
        this.K0 = gg0Var;
        p4aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        p4aVar.setIcon(phc.X);
        p4aVar.setTitle(new hge(btb.banner_big_permit_phone_book_contacts_title));
        p4aVar.setSubtitle(new hge(btb.banner_big_permit_phone_book_contacts_subtitle));
        p4aVar.x(context.getString(btb.banner_big_permit_phone_book_contacts_action_button_text), new d5(22, this));
    }
}
