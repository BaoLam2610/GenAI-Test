# Common Text Styles Guide

This document explains how to use the common text styles that have been created for consistent typography across all screens in the Training Android app.

## Overview

The app now uses a centralized text styling system with predefined text appearances that ensure consistency, maintainability, and proper theming support for both light and dark themes.

## Available Text Styles

### Heading Styles

#### `TextAppearance.Training.Headline1`
- **Use Case**: Large balance displays, main titles
- **Size**: 32sp
- **Weight**: Bold
- **Color**: Primary text color (adapts to theme)
- **Example**: Account balance amounts

#### `TextAppearance.Training.Headline2`
- **Use Case**: Account names, section titles
- **Size**: 24sp
- **Weight**: Bold
- **Color**: Primary text color (adapts to theme)
- **Example**: Account holder names

#### `TextAppearance.Training.Headline3`
- **Use Case**: Subsection titles, medium emphasis
- **Size**: 20sp
- **Weight**: Bold
- **Color**: Primary text color (adapts to theme)
- **Example**: Medium balance displays

#### `TextAppearance.Training.Headline4`
- **Use Case**: Card titles, form section headers
- **Size**: 18sp
- **Weight**: Bold
- **Color**: Primary text color (adapts to theme)
- **Example**: "Account Information" title

### Body Text Styles

#### `TextAppearance.Training.Body1`
- **Use Case**: Main content text, primary information
- **Size**: 16sp
- **Weight**: Normal
- **Color**: Primary text color (adapts to theme)
- **Example**: Account names in list items

#### `TextAppearance.Training.Body2`
- **Use Case**: Secondary content, descriptions
- **Size**: 14sp
- **Weight**: Normal
- **Color**: Primary text color (adapts to theme)
- **Example**: Account numbers, secondary information

### Caption Styles

#### `TextAppearance.Training.Caption`
- **Use Case**: Small text, metadata, timestamps
- **Size**: 12sp
- **Weight**: Normal
- **Color**: Secondary text color (adapts to theme)
- **Example**: Created dates, small labels

### Special Text Styles

#### `TextAppearance.Training.Balance`
- **Use Case**: Large balance displays
- **Size**: 32sp
- **Weight**: Bold
- **Color**: Primary color (always blue)
- **Example**: Main balance in account detail

#### `TextAppearance.Training.BalanceMedium`
- **Use Case**: Medium balance displays
- **Size**: 18sp
- **Weight**: Bold
- **Color**: Primary color (always blue)
- **Example**: Balance in account list items

#### `TextAppearance.Training.AccountType`
- **Use Case**: Account type badges (small)
- **Size**: 12sp
- **Weight**: Bold
- **Color**: White (for colored backgrounds)
- **Example**: Account type labels in list items

#### `TextAppearance.Training.AccountTypeLarge`
- **Use Case**: Account type badges (large)
- **Size**: 14sp
- **Weight**: Bold
- **Color**: White (for colored backgrounds)
- **Example**: Account type labels in detail view

### Label and Value Styles

#### `TextAppearance.Training.Label`
- **Use Case**: Form labels, field descriptions
- **Size**: 14sp
- **Weight**: Normal
- **Color**: Secondary text color (adapts to theme)
- **Example**: "Account Number", "Currency" labels

#### `TextAppearance.Training.LabelSmall`
- **Use Case**: Small labels, metadata
- **Size**: 12sp
- **Weight**: Normal
- **Color**: Secondary text color (adapts to theme)
- **Example**: Small descriptive text

#### `TextAppearance.Training.Value`
- **Use Case**: Form values, important data
- **Size**: 16sp
- **Weight**: Bold
- **Color**: Primary text color (adapts to theme)
- **Example**: Account numbers, currency values

#### `TextAppearance.Training.ValueSmall`
- **Use Case**: Small form values
- **Size**: 14sp
- **Weight**: Bold
- **Color**: Primary text color (adapts to theme)
- **Example**: Small data values

### Status Text Styles

#### `TextAppearance.Training.Error`
- **Use Case**: Error messages, validation errors
- **Size**: 14sp
- **Weight**: Normal
- **Color**: Error color (red)
- **Example**: Network error messages

#### `TextAppearance.Training.Success`
- **Use Case**: Success messages, confirmations
- **Size**: 14sp
- **Weight**: Normal
- **Color**: Success color (green)
- **Example**: "Data saved successfully"

#### `TextAppearance.Training.Info`
- **Use Case**: Information messages, tips
- **Size**: 14sp
- **Weight**: Normal
- **Color**: Info color (blue)
- **Example**: Help text, information notes

#### `TextAppearance.Training.Warning`
- **Use Case**: Warning messages, cautions
- **Size**: 14sp
- **Weight**: Normal
- **Color**: Warning color (orange)
- **Example**: "Please check your connection"

## How to Use

### In XML Layouts

Replace inline text attributes with `android:textAppearance`:

```xml
<!-- Before (Inline attributes) -->
<TextView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Account Name"
    android:textColor="@color/text_primary"
    android:textSize="16sp"
    android:textStyle="bold" />

<!-- After (Using common styles) -->
<TextView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Account Name"
    android:textAppearance="@style/TextAppearance.Training.Body1" />
```

### Examples by Use Case

#### Account Names
```xml
<TextView
    android:text="@{account.accountHolderName}"
    android:textAppearance="@style/TextAppearance.Training.Body1" />
```

#### Account Numbers
```xml
<TextView
    android:text="@{`Account: ` + account.accountNumber}"
    android:textAppearance="@style/TextAppearance.Training.Body2" />
```

#### Balance Amounts
```xml
<TextView
    android:text="@{account.formattedBalance}"
    android:textAppearance="@style/TextAppearance.Training.BalanceMedium" />
```

#### Account Types
```xml
<TextView
    android:text="@{account.accountType}"
    android:textAppearance="@style/TextAppearance.Training.AccountType" />
```

#### Form Labels
```xml
<TextView
    android:text="Account Number"
    android:textAppearance="@style/TextAppearance.Training.Label" />
```

#### Form Values
```xml
<TextView
    android:text="@{accountDetail.accountNumber}"
    android:textAppearance="@style/TextAppearance.Training.Value" />
```

## Benefits

1. **Consistency**: All text across the app follows the same styling rules
2. **Maintainability**: Change text styles in one place, affects everywhere
3. **Theme Support**: Automatic adaptation to light/dark themes
4. **Performance**: Better text rendering and caching
5. **Accessibility**: Consistent text sizing and contrast ratios
6. **Design System**: Professional, polished appearance

## Theme Adaptation

The text styles automatically adapt to the current theme:

- **Light Theme**: Uses `@color/text_primary` and `@color/text_secondary`
- **Dark Theme**: Uses `@color/text_primary_dark` and `@color/text_secondary_dark`

Special styles like `Balance` and `AccountType` maintain their specific colors across themes for visual consistency.

## Best Practices

1. **Always use text appearances** instead of inline text attributes
2. **Choose the appropriate style** based on the content's purpose and hierarchy
3. **Maintain consistency** by using the same style for similar content types
4. **Test both themes** to ensure proper contrast and readability
5. **Follow the hierarchy** - use Headline styles for titles, Body styles for content

## Migration Guide

When updating existing layouts:

1. Identify the text's purpose and hierarchy
2. Choose the appropriate text appearance style
3. Replace `android:textColor`, `android:textSize`, and `android:textStyle` with `android:textAppearance`
4. Test the appearance in both light and dark themes
5. Verify that the text is still readable and properly styled

## Future Enhancements

The text style system can be extended with:

- Custom font families
- Additional text sizes
- Animation support
- Accessibility improvements
- Localization considerations
