import { describe, it, expect } from "vitest";
import { add, subtract, multiply, divide } from "./calculator";

describe("calculator", () => {
  it("adds numbers", () => expect(add(2, 3)).toBe(5));
  it("subtracts numbers", () => expect(subtract(5, 2)).toBe(3));
  it("multiplies numbers", () => expect(multiply(3, 4)).toBe(12));
  it("divides numbers", () => expect(divide(10, 2)).toBe(5));
  it("throws on divide by zero", () => expect(() => divide(5, 0)).toThrow());
});
