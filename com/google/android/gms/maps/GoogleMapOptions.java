package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.ek8;
import defpackage.jjd;
import defpackage.mn;
import defpackage.o3;
import defpackage.udf;
import defpackage.wvb;

/* loaded from: classes.dex */
public final class GoogleMapOptions extends o3 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new udf(17);
    public static final Integer J0 = Integer.valueOf(Color.argb(255, 236, 233, 225));
    public Boolean A0;
    public Boolean B0;
    public Boolean F0;
    public int I0;
    public Boolean X;
    public Boolean Y;
    public Boolean Z;
    public Boolean a;
    public Boolean b;
    public CameraPosition o;
    public Boolean w0;
    public Boolean x0;
    public Boolean y0;
    public Boolean z0;
    public int c = -1;
    public Float C0 = null;
    public Float D0 = null;
    public LatLngBounds E0 = null;
    public Integer G0 = null;
    public String H0 = null;

    public static GoogleMapOptions b(Context context, AttributeSet attributeSet) {
        String string;
        LatLngBounds latLngBounds = null;
        if (attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, wvb.MapAttrs);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_mapType)) {
            googleMapOptions.c = typedArrayObtainAttributes.getInt(wvb.MapAttrs_mapType, -1);
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_zOrderOnTop)) {
            googleMapOptions.a = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_zOrderOnTop, false));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_useViewLifecycle)) {
            googleMapOptions.b = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_useViewLifecycle, false));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiCompass)) {
            googleMapOptions.Y = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiCompass, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiRotateGestures)) {
            googleMapOptions.y0 = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiRotateGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiScrollGesturesDuringRotateOrZoom)) {
            googleMapOptions.F0 = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiScrollGesturesDuringRotateOrZoom, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiScrollGestures)) {
            googleMapOptions.Z = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiScrollGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiTiltGestures)) {
            googleMapOptions.x0 = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiTiltGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiZoomGestures)) {
            googleMapOptions.w0 = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiZoomGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiZoomControls)) {
            googleMapOptions.X = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiZoomControls, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_liteMode)) {
            googleMapOptions.z0 = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_liteMode, false));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_uiMapToolbar)) {
            googleMapOptions.A0 = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_uiMapToolbar, true));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_ambientEnabled)) {
            googleMapOptions.B0 = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(wvb.MapAttrs_ambientEnabled, false));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_cameraMinZoomPreference)) {
            googleMapOptions.C0 = Float.valueOf(typedArrayObtainAttributes.getFloat(wvb.MapAttrs_cameraMinZoomPreference, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_cameraMinZoomPreference)) {
            googleMapOptions.D0 = Float.valueOf(typedArrayObtainAttributes.getFloat(wvb.MapAttrs_cameraMaxZoomPreference, Float.POSITIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_backgroundColor)) {
            googleMapOptions.G0 = Integer.valueOf(typedArrayObtainAttributes.getColor(wvb.MapAttrs_backgroundColor, J0.intValue()));
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_mapId) && (string = typedArrayObtainAttributes.getString(wvb.MapAttrs_mapId)) != null && !string.isEmpty()) {
            googleMapOptions.H0 = string;
        }
        if (typedArrayObtainAttributes.hasValue(wvb.MapAttrs_mapColorScheme)) {
            googleMapOptions.I0 = typedArrayObtainAttributes.getInt(wvb.MapAttrs_mapColorScheme, 0);
        }
        TypedArray typedArrayObtainAttributes2 = context.getResources().obtainAttributes(attributeSet, wvb.MapAttrs);
        Float fValueOf = typedArrayObtainAttributes2.hasValue(wvb.MapAttrs_latLngBoundsSouthWestLatitude) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(wvb.MapAttrs_latLngBoundsSouthWestLatitude, 0.0f)) : null;
        Float fValueOf2 = typedArrayObtainAttributes2.hasValue(wvb.MapAttrs_latLngBoundsSouthWestLongitude) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(wvb.MapAttrs_latLngBoundsSouthWestLongitude, 0.0f)) : null;
        Float fValueOf3 = typedArrayObtainAttributes2.hasValue(wvb.MapAttrs_latLngBoundsNorthEastLatitude) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(wvb.MapAttrs_latLngBoundsNorthEastLatitude, 0.0f)) : null;
        Float fValueOf4 = typedArrayObtainAttributes2.hasValue(wvb.MapAttrs_latLngBoundsNorthEastLongitude) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(wvb.MapAttrs_latLngBoundsNorthEastLongitude, 0.0f)) : null;
        typedArrayObtainAttributes2.recycle();
        if (fValueOf != null && fValueOf2 != null && fValueOf3 != null && fValueOf4 != null) {
            latLngBounds = new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
        }
        googleMapOptions.E0 = latLngBounds;
        TypedArray typedArrayObtainAttributes3 = context.getResources().obtainAttributes(attributeSet, wvb.MapAttrs);
        LatLng latLng = new LatLng(typedArrayObtainAttributes3.hasValue(wvb.MapAttrs_cameraTargetLat) ? typedArrayObtainAttributes3.getFloat(wvb.MapAttrs_cameraTargetLat, 0.0f) : 0.0f, typedArrayObtainAttributes3.hasValue(wvb.MapAttrs_cameraTargetLng) ? typedArrayObtainAttributes3.getFloat(wvb.MapAttrs_cameraTargetLng, 0.0f) : 0.0f);
        float f = typedArrayObtainAttributes3.hasValue(wvb.MapAttrs_cameraZoom) ? typedArrayObtainAttributes3.getFloat(wvb.MapAttrs_cameraZoom, 0.0f) : 0.0f;
        float f2 = typedArrayObtainAttributes3.hasValue(wvb.MapAttrs_cameraBearing) ? typedArrayObtainAttributes3.getFloat(wvb.MapAttrs_cameraBearing, 0.0f) : 0.0f;
        float f3 = typedArrayObtainAttributes3.hasValue(wvb.MapAttrs_cameraTilt) ? typedArrayObtainAttributes3.getFloat(wvb.MapAttrs_cameraTilt, 0.0f) : 0.0f;
        typedArrayObtainAttributes3.recycle();
        googleMapOptions.o = new CameraPosition(latLng, f, f3, f2);
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public final String toString() {
        mn mnVar = new mn(this);
        mnVar.r(Integer.valueOf(this.c), "MapType");
        mnVar.r(this.z0, "LiteMode");
        mnVar.r(this.o, "Camera");
        mnVar.r(this.Y, "CompassEnabled");
        mnVar.r(this.X, "ZoomControlsEnabled");
        mnVar.r(this.Z, "ScrollGesturesEnabled");
        mnVar.r(this.w0, "ZoomGesturesEnabled");
        mnVar.r(this.x0, "TiltGesturesEnabled");
        mnVar.r(this.y0, "RotateGesturesEnabled");
        mnVar.r(this.F0, "ScrollGesturesEnabledDuringRotateOrZoom");
        mnVar.r(this.A0, "MapToolbarEnabled");
        mnVar.r(this.B0, "AmbientEnabled");
        mnVar.r(this.C0, "MinZoomPreference");
        mnVar.r(this.D0, "MaxZoomPreference");
        mnVar.r(this.G0, "BackgroundColor");
        mnVar.r(this.E0, "LatLngBoundsForCameraTarget");
        mnVar.r(this.a, "ZOrderOnTop");
        mnVar.r(this.b, "UseViewLifecycleInFragment");
        mnVar.r(Integer.valueOf(this.I0), "mapColorScheme");
        return mnVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        byte bW = jjd.W(this.a);
        ek8.p0(parcel, 2, 4);
        parcel.writeInt(bW);
        byte bW2 = jjd.W(this.b);
        ek8.p0(parcel, 3, 4);
        parcel.writeInt(bW2);
        int i2 = this.c;
        ek8.p0(parcel, 4, 4);
        parcel.writeInt(i2);
        ek8.j0(parcel, 5, this.o, i);
        byte bW3 = jjd.W(this.X);
        ek8.p0(parcel, 6, 4);
        parcel.writeInt(bW3);
        byte bW4 = jjd.W(this.Y);
        ek8.p0(parcel, 7, 4);
        parcel.writeInt(bW4);
        byte bW5 = jjd.W(this.Z);
        ek8.p0(parcel, 8, 4);
        parcel.writeInt(bW5);
        byte bW6 = jjd.W(this.w0);
        ek8.p0(parcel, 9, 4);
        parcel.writeInt(bW6);
        byte bW7 = jjd.W(this.x0);
        ek8.p0(parcel, 10, 4);
        parcel.writeInt(bW7);
        byte bW8 = jjd.W(this.y0);
        ek8.p0(parcel, 11, 4);
        parcel.writeInt(bW8);
        byte bW9 = jjd.W(this.z0);
        ek8.p0(parcel, 12, 4);
        parcel.writeInt(bW9);
        byte bW10 = jjd.W(this.A0);
        ek8.p0(parcel, 14, 4);
        parcel.writeInt(bW10);
        byte bW11 = jjd.W(this.B0);
        ek8.p0(parcel, 15, 4);
        parcel.writeInt(bW11);
        ek8.h0(parcel, 16, this.C0);
        ek8.h0(parcel, 17, this.D0);
        ek8.j0(parcel, 18, this.E0, i);
        byte bW12 = jjd.W(this.F0);
        ek8.p0(parcel, 19, 4);
        parcel.writeInt(bW12);
        Integer num = this.G0;
        if (num != null) {
            ek8.p0(parcel, 20, 4);
            parcel.writeInt(num.intValue());
        }
        ek8.k0(parcel, 21, this.H0);
        int i3 = this.I0;
        ek8.p0(parcel, 23, 4);
        parcel.writeInt(i3);
        ek8.o0(parcel, iN0);
    }
}
