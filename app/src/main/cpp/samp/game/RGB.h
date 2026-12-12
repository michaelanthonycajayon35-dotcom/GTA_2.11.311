//
// Created by x1y2z on 11.04.2023.
//

#ifndef LIVERUSSIA_RGB_H
#define LIVERUSSIA_RGB_H

#include <cstdint>
#include <cmath>
#include <random>

struct RwRGBA {
    uint8_t red{}, green{}, blue{}, alpha{};
};

struct RwRGBAReal {
    float red{}, green{}, blue{}, alpha{};
};

class CRGB {
public:
    uint8_t r{}, g{}, b{};
};

class CRGBA {
public:
    uint8_t r{}, g{}, b{}, a{255};

    CRGBA() = default;
    CRGBA(uint8_t red, uint8_t green, uint8_t blue, uint8_t alpha = 255)
        : r(red), g(green), b(blue), a(alpha) {}
    CRGBA(RwRGBAReal rgba);

    void RainbowCycle(uint32_t t);
    void Set(uint8_t red, uint8_t green, uint8_t blue);
    void Set(uint8_t red, uint8_t green, uint8_t blue, uint8_t alpha);
    void Set(uint32_t intValue);
    void Set(const CRGBA& rhs);
    void Set(const CRGBA& rhs, uint8_t alpha);
    void Set(const RwRGBA& rwcolor);
    uint32_t ToInt() const;
    uint32_t ToIntARGB() const;
    static CRGBA RandomColor();
    RwRGBA* ToRwRGBA();
    void FromRwRGBA(const RwRGBA& rwcolor);
    void FromARGB(uint32_t intValue);
    static CRGBA FromInt32(int32_t red, int32_t green, int32_t blue, int32_t alpha);
    void Invert();
    CRGBA Inverted() const;
    bool operator==(const CRGBA& rhs) const;
    CRGBA& operator=(const CRGBA& rhs);
    CRGBA ToRGB() const;
};

#endif //LIVERUSSIA_RGB_H
