package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.SwitchCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class py1 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ py1(int i, Class cls, String str) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((qy2) obj).x0);
            case 6:
                return Float.valueOf(((qy2) obj).y0);
            case 7:
                return Float.valueOf(((dn4) obj).b());
            case 8:
                return Float.valueOf(((xc7) obj).x0);
            case 9:
                return Float.valueOf(((zc7) obj).y0);
            case 10:
                return Float.valueOf(((SwitchCompat) obj).R0);
            case 11:
                return Float.valueOf(((View) obj).getTransitionAlpha());
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                sy1 sy1Var = (sy1) obj;
                PointF pointF = (PointF) obj2;
                sy1Var.getClass();
                sy1Var.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                sy1Var.b = iRound;
                int i = sy1Var.f + 1;
                sy1Var.f = i;
                if (i == sy1Var.g) {
                    int i2 = sy1Var.a;
                    int i3 = sy1Var.c;
                    int i4 = sy1Var.d;
                    py1 py1Var = ocf.a;
                    sy1Var.e.setLeftTopRightBottom(i2, iRound, i3, i4);
                    sy1Var.f = 0;
                    sy1Var.g = 0;
                    break;
                }
                break;
            case 1:
                sy1 sy1Var2 = (sy1) obj;
                PointF pointF2 = (PointF) obj2;
                sy1Var2.getClass();
                sy1Var2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                sy1Var2.d = iRound2;
                int i5 = sy1Var2.g + 1;
                sy1Var2.g = i5;
                if (sy1Var2.f == i5) {
                    int i6 = sy1Var2.a;
                    int i7 = sy1Var2.b;
                    int i8 = sy1Var2.c;
                    py1 py1Var2 = ocf.a;
                    sy1Var2.e.setLeftTopRightBottom(i6, i7, i8, iRound2);
                    sy1Var2.f = 0;
                    sy1Var2.g = 0;
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int left = view.getLeft();
                int top = view.getTop();
                int iRound3 = Math.round(pointF3.x);
                int iRound4 = Math.round(pointF3.y);
                py1 py1Var3 = ocf.a;
                view.setLeftTopRightBottom(left, top, iRound3, iRound4);
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                int iRound5 = Math.round(pointF4.x);
                int iRound6 = Math.round(pointF4.y);
                int right = view2.getRight();
                int bottom = view2.getBottom();
                py1 py1Var4 = ocf.a;
                view2.setLeftTopRightBottom(iRound5, iRound6, right, bottom);
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound7 = Math.round(pointF5.x);
                int iRound8 = Math.round(pointF5.y);
                int width = view3.getWidth() + iRound7;
                int height = view3.getHeight() + iRound8;
                py1 py1Var5 = ocf.a;
                view3.setLeftTopRightBottom(iRound7, iRound8, width, height);
                break;
            case 5:
                qy2 qy2Var = (qy2) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                qy2Var.x0 = fFloatValue;
                int i9 = (int) (fFloatValue * 5400.0f);
                ArrayList arrayList = (ArrayList) qy2Var.c;
                pn4 pn4Var = (pn4) arrayList.get(0);
                float f = qy2Var.x0 * 1520.0f;
                pn4Var.a = (-20.0f) + f;
                pn4Var.b = f;
                int i10 = 0;
                while (true) {
                    p85 p85Var = qy2Var.Y;
                    if (i10 >= 4) {
                        float f2 = pn4Var.a;
                        float f3 = pn4Var.b;
                        pn4Var.a = (((f3 - f2) * qy2Var.y0) + f2) / 360.0f;
                        pn4Var.b = f3 / 360.0f;
                        int i11 = 0;
                        while (true) {
                            if (i11 < 4) {
                                float fJ = ibe.J(i9, qy2.C0[i11], 333);
                                if (fJ < 0.0f || fJ > 1.0f) {
                                    i11++;
                                } else {
                                    int i12 = i11 + qy2Var.w0;
                                    int[] iArr = qy2Var.Z.c;
                                    int length = i12 % iArr.length;
                                    int length2 = (1 + length) % iArr.length;
                                    int i13 = iArr[length];
                                    int i14 = iArr[length2];
                                    float interpolation = p85Var.getInterpolation(fJ);
                                    pn4 pn4Var2 = (pn4) arrayList.get(0);
                                    Integer numValueOf = Integer.valueOf(i13);
                                    Integer numValueOf2 = Integer.valueOf(i14);
                                    int iIntValue = numValueOf.intValue();
                                    float f4 = ((iIntValue >> 24) & 255) / 255.0f;
                                    int iIntValue2 = numValueOf2.intValue();
                                    float f5 = ((iIntValue2 >> 24) & 255) / 255.0f;
                                    float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
                                    float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
                                    float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
                                    float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
                                    float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
                                    float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
                                    float fG = us8.g(f5, f4, interpolation, f4);
                                    float fG2 = us8.g(fPow4, fPow, interpolation, fPow);
                                    float fG3 = us8.g(fPow5, fPow2, interpolation, fPow2);
                                    float fG4 = us8.g(fPow6, fPow3, interpolation, fPow3);
                                    float fPow7 = ((float) Math.pow(fG2, 0.45454545454545453d)) * 255.0f;
                                    float fPow8 = ((float) Math.pow(fG3, 0.45454545454545453d)) * 255.0f;
                                    pn4Var2.c = Integer.valueOf(Math.round(((float) Math.pow(fG4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fG * 255.0f) << 24) | (Math.round(fPow8) << 8)).intValue();
                                }
                            }
                        }
                        ((pv6) qy2Var.b).invalidateSelf();
                        break;
                    } else {
                        pn4Var.b = (p85Var.getInterpolation(ibe.J(i9, qy2.A0[i10], 667)) * 250.0f) + pn4Var.b;
                        pn4Var.a = (p85Var.getInterpolation(ibe.J(i9, qy2.B0[i10], 667)) * 250.0f) + pn4Var.a;
                        i10++;
                    }
                }
                break;
            case 6:
                ((qy2) obj).y0 = ((Float) obj2).floatValue();
                break;
            case 7:
                dn4 dn4Var = (dn4) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (dn4Var.w0 != fFloatValue2) {
                    dn4Var.w0 = fFloatValue2;
                    dn4Var.invalidateSelf();
                    break;
                }
                break;
            case 8:
                xc7 xc7Var = (xc7) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                xc7Var.x0 = fFloatValue3;
                ArrayList arrayList2 = (ArrayList) xc7Var.c;
                ((pn4) arrayList2.get(0)).a = 0.0f;
                float fJ2 = ibe.J((int) (fFloatValue3 * 333.0f), 0, 667);
                pn4 pn4Var3 = (pn4) arrayList2.get(0);
                pn4 pn4Var4 = (pn4) arrayList2.get(1);
                p85 p85Var2 = xc7Var.X;
                float interpolation2 = p85Var2.getInterpolation(fJ2);
                pn4Var4.a = interpolation2;
                pn4Var3.b = interpolation2;
                pn4 pn4Var5 = (pn4) arrayList2.get(1);
                pn4 pn4Var6 = (pn4) arrayList2.get(2);
                float interpolation3 = p85Var2.getInterpolation(fJ2 + 0.49925038f);
                pn4Var6.a = interpolation3;
                pn4Var5.b = interpolation3;
                ((pn4) arrayList2.get(2)).b = 1.0f;
                if (xc7Var.w0 && ((pn4) arrayList2.get(1)).b < 1.0f) {
                    ((pn4) arrayList2.get(2)).c = ((pn4) arrayList2.get(1)).c;
                    ((pn4) arrayList2.get(1)).c = ((pn4) arrayList2.get(0)).c;
                    ((pn4) arrayList2.get(0)).c = xc7Var.Y.c[xc7Var.Z];
                    xc7Var.w0 = false;
                }
                ((pv6) xc7Var.b).invalidateSelf();
                break;
            case 9:
                zc7 zc7Var = (zc7) obj;
                float fFloatValue4 = ((Float) obj2).floatValue();
                zc7Var.y0 = fFloatValue4;
                int i15 = (int) (fFloatValue4 * 1800.0f);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList3 = (ArrayList) zc7Var.c;
                    if (i16 >= arrayList3.size()) {
                        if (zc7Var.x0) {
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                ((pn4) it.next()).c = zc7Var.Z.c[zc7Var.w0];
                            }
                            zc7Var.x0 = false;
                        }
                        ((pv6) zc7Var.b).invalidateSelf();
                        break;
                    } else {
                        pn4 pn4Var7 = (pn4) arrayList3.get(i16);
                        int[] iArr2 = zc7.B0;
                        int i17 = i16 * 2;
                        int i18 = iArr2[i17];
                        int[] iArr3 = zc7.A0;
                        float fJ3 = ibe.J(i15, i18, iArr3[i17]);
                        Interpolator[] interpolatorArr = zc7Var.Y;
                        pn4Var7.a = xy6.i(interpolatorArr[i17].getInterpolation(fJ3), 0.0f, 1.0f);
                        int i19 = i17 + 1;
                        pn4Var7.b = xy6.i(interpolatorArr[i19].getInterpolation(ibe.J(i15, iArr2[i19], iArr3[i19])), 0.0f, 1.0f);
                        i16++;
                    }
                }
            case 10:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 11:
                ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
