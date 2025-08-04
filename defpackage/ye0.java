package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class ye0 {
    public final xe0 a;
    public final xe0 b = new xe0();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;

    public ye0(int i, int i2, Context context) throws XmlPullParserException, Resources.NotFoundException, IOException {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        xe0 xe0Var = new xe0();
        int i3 = xe0Var.a;
        if (i3 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i3);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
                attributeSet = attributeSetAsAttributeSet;
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i3));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayD = she.d(context, attributeSet, xvb.Badge, i, styleAttribute == 0 ? i2 : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayD.getDimensionPixelSize(xvb.Badge_badgeRadius, -1);
        this.i = context.getResources().getDimensionPixelSize(vmb.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(vmb.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayD.getDimensionPixelSize(xvb.Badge_badgeWithTextRadius, -1);
        this.e = typedArrayD.getDimension(xvb.Badge_badgeWidth, resources.getDimension(vmb.m3_badge_size));
        this.g = typedArrayD.getDimension(xvb.Badge_badgeWithTextWidth, resources.getDimension(vmb.m3_badge_with_text_size));
        this.f = typedArrayD.getDimension(xvb.Badge_badgeHeight, resources.getDimension(vmb.m3_badge_size));
        this.h = typedArrayD.getDimension(xvb.Badge_badgeWithTextHeight, resources.getDimension(vmb.m3_badge_with_text_size));
        this.k = typedArrayD.getInt(xvb.Badge_offsetAlignmentMode, 1);
        xe0 xe0Var2 = this.b;
        int i4 = xe0Var.x0;
        xe0Var2.x0 = i4 == -2 ? 255 : i4;
        int i5 = xe0Var.z0;
        if (i5 != -2) {
            xe0Var2.z0 = i5;
        } else if (typedArrayD.hasValue(xvb.Badge_number)) {
            this.b.z0 = typedArrayD.getInt(xvb.Badge_number, 0);
        } else {
            this.b.z0 = -1;
        }
        String str = xe0Var.y0;
        if (str != null) {
            this.b.y0 = str;
        } else if (typedArrayD.hasValue(xvb.Badge_badgeText)) {
            this.b.y0 = typedArrayD.getString(xvb.Badge_badgeText);
        }
        xe0 xe0Var3 = this.b;
        xe0Var3.D0 = xe0Var.D0;
        CharSequence charSequence = xe0Var.E0;
        xe0Var3.E0 = charSequence == null ? context.getString(wsb.mtrl_badge_numberless_content_description) : charSequence;
        xe0 xe0Var4 = this.b;
        int i6 = xe0Var.F0;
        xe0Var4.F0 = i6 == 0 ? qsb.mtrl_badge_content_description : i6;
        int i7 = xe0Var.G0;
        xe0Var4.G0 = i7 == 0 ? wsb.mtrl_exceed_max_badge_number_content_description : i7;
        Boolean bool = xe0Var.I0;
        xe0Var4.I0 = Boolean.valueOf(bool == null || bool.booleanValue());
        xe0 xe0Var5 = this.b;
        int i8 = xe0Var.A0;
        xe0Var5.A0 = i8 == -2 ? typedArrayD.getInt(xvb.Badge_maxCharacterCount, -2) : i8;
        xe0 xe0Var6 = this.b;
        int i9 = xe0Var.B0;
        xe0Var6.B0 = i9 == -2 ? typedArrayD.getInt(xvb.Badge_maxNumber, -2) : i9;
        xe0 xe0Var7 = this.b;
        Integer num = xe0Var.X;
        xe0Var7.X = Integer.valueOf(num == null ? typedArrayD.getResourceId(xvb.Badge_badgeShapeAppearance, kvb.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        xe0 xe0Var8 = this.b;
        Integer num2 = xe0Var.Y;
        xe0Var8.Y = Integer.valueOf(num2 == null ? typedArrayD.getResourceId(xvb.Badge_badgeShapeAppearanceOverlay, 0) : num2.intValue());
        xe0 xe0Var9 = this.b;
        Integer num3 = xe0Var.Z;
        xe0Var9.Z = Integer.valueOf(num3 == null ? typedArrayD.getResourceId(xvb.Badge_badgeWithTextShapeAppearance, kvb.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        xe0 xe0Var10 = this.b;
        Integer num4 = xe0Var.w0;
        xe0Var10.w0 = Integer.valueOf(num4 == null ? typedArrayD.getResourceId(xvb.Badge_badgeWithTextShapeAppearanceOverlay, 0) : num4.intValue());
        xe0 xe0Var11 = this.b;
        Integer num5 = xe0Var.b;
        xe0Var11.b = Integer.valueOf(num5 == null ? wx3.i(context, typedArrayD, xvb.Badge_backgroundColor).getDefaultColor() : num5.intValue());
        xe0 xe0Var12 = this.b;
        Integer num6 = xe0Var.o;
        xe0Var12.o = Integer.valueOf(num6 == null ? typedArrayD.getResourceId(xvb.Badge_badgeTextAppearance, kvb.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = xe0Var.c;
        if (num7 != null) {
            this.b.c = num7;
        } else if (typedArrayD.hasValue(xvb.Badge_badgeTextColor)) {
            this.b.c = Integer.valueOf(wx3.i(context, typedArrayD, xvb.Badge_badgeTextColor).getDefaultColor());
        } else {
            int iIntValue = this.b.o.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, xvb.TextAppearance);
            typedArrayObtainStyledAttributes.getDimension(xvb.TextAppearance_android_textSize, 0.0f);
            ColorStateList colorStateListI = wx3.i(context, typedArrayObtainStyledAttributes, xvb.TextAppearance_android_textColor);
            wx3.i(context, typedArrayObtainStyledAttributes, xvb.TextAppearance_android_textColorHint);
            wx3.i(context, typedArrayObtainStyledAttributes, xvb.TextAppearance_android_textColorLink);
            typedArrayObtainStyledAttributes.getInt(xvb.TextAppearance_android_textStyle, 0);
            typedArrayObtainStyledAttributes.getInt(xvb.TextAppearance_android_typeface, 1);
            int i10 = xvb.TextAppearance_fontFamily;
            i10 = typedArrayObtainStyledAttributes.hasValue(i10) ? i10 : xvb.TextAppearance_android_fontFamily;
            typedArrayObtainStyledAttributes.getResourceId(i10, 0);
            typedArrayObtainStyledAttributes.getString(i10);
            typedArrayObtainStyledAttributes.getBoolean(xvb.TextAppearance_textAllCaps, false);
            wx3.i(context, typedArrayObtainStyledAttributes, xvb.TextAppearance_android_shadowColor);
            typedArrayObtainStyledAttributes.getFloat(xvb.TextAppearance_android_shadowDx, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(xvb.TextAppearance_android_shadowDy, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(xvb.TextAppearance_android_shadowRadius, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, xvb.MaterialTextAppearance);
            typedArrayObtainStyledAttributes2.hasValue(xvb.MaterialTextAppearance_android_letterSpacing);
            typedArrayObtainStyledAttributes2.getFloat(xvb.MaterialTextAppearance_android_letterSpacing, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.b.c = Integer.valueOf(colorStateListI.getDefaultColor());
        }
        xe0 xe0Var13 = this.b;
        Integer num8 = xe0Var.H0;
        xe0Var13.H0 = Integer.valueOf(num8 == null ? typedArrayD.getInt(xvb.Badge_badgeGravity, 8388661) : num8.intValue());
        xe0 xe0Var14 = this.b;
        Integer num9 = xe0Var.J0;
        xe0Var14.J0 = Integer.valueOf(num9 == null ? typedArrayD.getDimensionPixelSize(xvb.Badge_badgeWidePadding, resources.getDimensionPixelSize(vmb.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        xe0 xe0Var15 = this.b;
        Integer num10 = xe0Var.K0;
        xe0Var15.K0 = Integer.valueOf(num10 == null ? typedArrayD.getDimensionPixelSize(xvb.Badge_badgeVerticalPadding, resources.getDimensionPixelSize(vmb.m3_badge_with_text_vertical_padding)) : num10.intValue());
        xe0 xe0Var16 = this.b;
        Integer num11 = xe0Var.L0;
        xe0Var16.L0 = Integer.valueOf(num11 == null ? typedArrayD.getDimensionPixelOffset(xvb.Badge_horizontalOffset, 0) : num11.intValue());
        xe0 xe0Var17 = this.b;
        Integer num12 = xe0Var.M0;
        xe0Var17.M0 = Integer.valueOf(num12 == null ? typedArrayD.getDimensionPixelOffset(xvb.Badge_verticalOffset, 0) : num12.intValue());
        xe0 xe0Var18 = this.b;
        Integer num13 = xe0Var.N0;
        xe0Var18.N0 = Integer.valueOf(num13 == null ? typedArrayD.getDimensionPixelOffset(xvb.Badge_horizontalOffsetWithText, xe0Var18.L0.intValue()) : num13.intValue());
        xe0 xe0Var19 = this.b;
        Integer num14 = xe0Var.O0;
        xe0Var19.O0 = Integer.valueOf(num14 == null ? typedArrayD.getDimensionPixelOffset(xvb.Badge_verticalOffsetWithText, xe0Var19.M0.intValue()) : num14.intValue());
        xe0 xe0Var20 = this.b;
        Integer num15 = xe0Var.R0;
        xe0Var20.R0 = Integer.valueOf(num15 == null ? typedArrayD.getDimensionPixelOffset(xvb.Badge_largeFontVerticalOffsetAdjustment, 0) : num15.intValue());
        xe0 xe0Var21 = this.b;
        Integer num16 = xe0Var.P0;
        xe0Var21.P0 = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        xe0 xe0Var22 = this.b;
        Integer num17 = xe0Var.Q0;
        xe0Var22.Q0 = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        xe0 xe0Var23 = this.b;
        Boolean bool2 = xe0Var.S0;
        xe0Var23.S0 = Boolean.valueOf(bool2 == null ? typedArrayD.getBoolean(xvb.Badge_autoAdjustToWithinGrandparentBounds, false) : bool2.booleanValue());
        typedArrayD.recycle();
        Locale locale = xe0Var.C0;
        if (locale == null) {
            this.b.C0 = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.b.C0 = locale;
        }
        this.a = xe0Var;
    }
}
