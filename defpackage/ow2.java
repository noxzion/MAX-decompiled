package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import ru.ok.messages.settings.FrgBaseSettings;
import ru.ok.messages.views.widgets.TamAvatarView;

/* loaded from: classes2.dex */
public final class ow2 extends g4d {
    public final /* synthetic */ int T0;
    public final View U0;
    public final View V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow2(View view, FrgBaseSettings frgBaseSettings, int i) {
        super(view, frgBaseSettings);
        final int i2 = 0;
        this.T0 = i;
        switch (i) {
            case 3:
                super(view, frgBaseSettings);
                if (frgBaseSettings != null) {
                    at7.i(view, new j6(this) { // from class: uhe
                        public final /* synthetic */ ow2 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.j6
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    ow2 ow2Var = this.b;
                                    e4d e4dVar = ow2Var.Q0;
                                    ow2Var.R0.v1(e4dVar.a, e4dVar.X);
                                    break;
                                default:
                                    ow2 ow2Var2 = this.b;
                                    ow2Var2.R0.u1(ow2Var2.Q0.a);
                                    break;
                            }
                        }
                    });
                }
                Context context = view.getContext();
                r7e r7eVar = wce.a0;
                wce wceVarE = fja.E(context);
                ImageView imageView = (ImageView) view.findViewById(yqb.row_setting_theme__iv__selected);
                this.V0 = imageView;
                imageView.setColorFilter(wceVarE.k);
                ImageView imageView2 = (ImageView) view.findViewById(yqb.row_setting_theme__iv__forward);
                this.U0 = imageView2;
                imageView2.setColorFilter(wceVarE.k);
                imageView2.setBackground(wceVarE.a());
                if (frgBaseSettings != null) {
                    final int i3 = 1;
                    at7.i(imageView2, new j6(this) { // from class: uhe
                        public final /* synthetic */ ow2 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.j6
                        public final void run() {
                            switch (i3) {
                                case 0:
                                    ow2 ow2Var = this.b;
                                    e4d e4dVar = ow2Var.Q0;
                                    ow2Var.R0.v1(e4dVar.a, e4dVar.X);
                                    break;
                                default:
                                    ow2 ow2Var2 = this.b;
                                    ow2Var2.R0.u1(ow2Var2.Q0.a);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                this.V0 = (TamAvatarView) view.findViewById(yqb.row_setting_contact__av_view);
                TextView textView = (TextView) view.findViewById(yqb.row_contact_base__tv_name);
                this.U0 = textView;
                new yge(textView, e07.a(textView.getContext())).a();
                textView.setTextColor(this.S0.F);
                ((TextView) view.findViewById(yqb.row_contact_base__tv_last_seen)).setTextColor(this.S0.M);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    @Override // defpackage.g4d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(defpackage.e4d r5, boolean r6) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow2.A(e4d, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow2(ViewGroup viewGroup, LayoutInflater layoutInflater, FrgBaseSettings frgBaseSettings, int i) {
        super(viewGroup, frgBaseSettings);
        this.T0 = i;
        switch (i) {
            case 2:
                super(viewGroup, frgBaseSettings);
                View viewInflate = layoutInflater.inflate(zrb.row_setting_online, viewGroup, false);
                View viewFindViewById = viewInflate.findViewById(yqb.row_setting_online__circle);
                this.V0 = viewFindViewById;
                viewFindViewById.setBackground(swb.H(Integer.valueOf(this.S0.k), null, null));
                TextView textView = (TextView) viewInflate.findViewById(yqb.row_setting_online__tv);
                this.U0 = textView;
                Context context = textView.getContext();
                r7e r7eVar = wce.a0;
                textView.setTextColor(fja.E(context).F);
                FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(yqb.row_setting__fl_value);
                frameLayout.addView(viewInflate);
                frameLayout.setVisibility(0);
                break;
            default:
                Context context2 = viewGroup.getContext();
                r7e r7eVar2 = wce.a0;
                wce wceVarE = fja.E(context2);
                View viewInflate2 = layoutInflater.inflate(zrb.row_setting_checkbox, viewGroup, false);
                FrameLayout frameLayout2 = (FrameLayout) viewGroup.findViewById(yqb.row_setting__fl_value);
                frameLayout2.addView(viewInflate2);
                frameLayout2.setVisibility(0);
                SwitchCompat switchCompat = (SwitchCompat) viewInflate2.findViewById(yqb.row_checkbox_setting__cb_check);
                this.V0 = switchCompat;
                js.c(wceVarE, switchCompat);
                TextView textView2 = (TextView) viewInflate2.findViewById(yqb.row_checkbox_setting__tv_value);
                this.U0 = textView2;
                textView2.setTextColor(wceVarE.M);
                at7.C(this.M0, this.J0.C);
                viewGroup.setOnClickListener(new d5(19, this));
                break;
        }
    }
}
