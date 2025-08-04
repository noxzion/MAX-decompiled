package defpackage;

import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.List;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes.dex */
public final class twc extends b7c {
    public static final /* synthetic */ int P0 = 0;
    public final i08 J0;
    public final OneMeDraweeView K0;
    public final View L0;
    public qwc M0;
    public Uri N0;
    public Uri O0;

    public twc(i08 i08Var, OneMeDraweeView oneMeDraweeView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, FrameLayout frameLayout) {
        super(frameLayout);
        this.J0 = i08Var;
        this.K0 = oneMeDraweeView;
        this.L0 = appCompatImageView2;
        final int i = 0;
        a24.Z(oneMeDraweeView, 300L, new View.OnClickListener(this) { // from class: swc
            public final /* synthetic */ twc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        twc twcVar = this.b;
                        qwc qwcVar = twcVar.M0;
                        if (qwcVar != null) {
                            i08 i08Var2 = twcVar.J0;
                            i08Var2.x0.n(new bz7(qwcVar, ((List) i08Var2.B0.getValue()).indexOf(qwcVar)));
                            break;
                        }
                        break;
                    default:
                        twc twcVar2 = this.b;
                        qwc qwcVar2 = twcVar2.M0;
                        if (qwcVar2 != null) {
                            twcVar2.J0.x0.n(new xy7(qwcVar2));
                            break;
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        a24.Z(appCompatImageView, 300L, new View.OnClickListener(this) { // from class: swc
            public final /* synthetic */ twc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        twc twcVar = this.b;
                        qwc qwcVar = twcVar.M0;
                        if (qwcVar != null) {
                            i08 i08Var2 = twcVar.J0;
                            i08Var2.x0.n(new bz7(qwcVar, ((List) i08Var2.B0.getValue()).indexOf(qwcVar)));
                            break;
                        }
                        break;
                    default:
                        twc twcVar2 = this.b;
                        qwc qwcVar2 = twcVar2.M0;
                        if (qwcVar2 != null) {
                            twcVar2.J0.x0.n(new xy7(qwcVar2));
                            break;
                        }
                        break;
                }
            }
        });
    }
}
